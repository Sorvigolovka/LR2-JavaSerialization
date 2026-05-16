package strategy2;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// NOT Serializable
class Author {
    private String firstName;
    private String lastName;
    public Author() {}
    public Author(String firstName, String lastName) { this.firstName = firstName; this.lastName = lastName; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    @Override public String toString() { return firstName + " " + lastName; }
}

// NOT Serializable
class Book {
    private String title;
    private Author author;
    private int year;
    public Book() {}
    public Book(String title, Author author, int year) { this.title = title; this.author = author; this.year = year; }
    public String getTitle() { return title; }
    public Author getAuthor() { return author; }
    public int getYear() { return year; }
    @Override public String toString() { return "'" + title + "' (" + author + ", " + year + ")"; }
}

// NOT Serializable
class Reader {
    private String name;
    private int cardNumber;
    public Reader() {}
    public Reader(String name, int cardNumber) { this.name = name; this.cardNumber = cardNumber; }
    public String getName() { return name; }
    public int getCardNumber() { return cardNumber; }
    @Override public String toString() { return name + " (квиток #" + cardNumber + ")"; }
}

class Bookshelf implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private transient List<Book> books = new ArrayList<>();

    public Bookshelf() { books = new ArrayList<>(); }
    public Bookshelf(String name) { this.name = name; this.books = new ArrayList<>(); }
    public void addBook(Book b) { books.add(b); }
    public List<Book> getBooks() { return books; }

    public Book removeBook(String title) {
        for (int i = 0; i < books.size(); i++)
            if (books.get(i).getTitle().equals(title)) return books.remove(i);
        return null;
    }

    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();
        oos.writeInt(books.size());
        for (Book b : books) {
            oos.writeUTF(b.getTitle());
            oos.writeUTF(b.getAuthor().getFirstName());
            oos.writeUTF(b.getAuthor().getLastName());
            oos.writeInt(b.getYear());
        }
    }

    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();
        int size = ois.readInt();
        books = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            String title = ois.readUTF();
            String firstName = ois.readUTF();
            String lastName = ois.readUTF();
            int year = ois.readInt();
            books.add(new Book(title, new Author(firstName, lastName), year));
        }
    }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder("Шафа '").append(name).append("', мiстить книг: ").append(books.size());
        for (Book b : books) sb.append("\n    Книга: [").append(b).append("]");
        return sb.toString();
    }
}

class Rental implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient Book book;
    private transient Reader reader;
    private LocalDate date;

    public Rental() {}
    public Rental(Book book, Reader reader, LocalDate date) {
        this.book = book; this.reader = reader; this.date = date;
    }

    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();
        oos.writeUTF(book.getTitle());
        oos.writeUTF(book.getAuthor().getFirstName());
        oos.writeUTF(book.getAuthor().getLastName());
        oos.writeInt(book.getYear());
        oos.writeUTF(reader.getName());
        oos.writeInt(reader.getCardNumber());
    }

    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();
        String title = ois.readUTF();
        String aFirst = ois.readUTF();
        String aLast = ois.readUTF();
        int year = ois.readInt();
        book = new Book(title, new Author(aFirst, aLast), year);
        reader = new Reader(ois.readUTF(), ois.readInt());
    }

    @Override public String toString() {
        return book.getTitle() + " видана читачу " + reader.getName() + " (" + date + ")";
    }
}

class Library implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Bookshelf> shelves = new ArrayList<>();
    private transient List<Reader> readers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    public void addShelf(Bookshelf s) { shelves.add(s); }
    public void addReader(Reader r) { readers.add(r); }
    public void rentBook(Bookshelf shelf, String title, Reader reader) {
        Book b = shelf.removeBook(title);
        if (b != null) rentals.add(new Rental(b, reader, LocalDate.now()));
    }

    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();
        oos.writeInt(readers.size());
        for (Reader r : readers) { oos.writeUTF(r.getName()); oos.writeInt(r.getCardNumber()); }
    }

    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();
        int size = ois.readInt();
        readers = new ArrayList<>();
        for (int i = 0; i < size; i++) readers.add(new Reader(ois.readUTF(), ois.readInt()));
    }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Bookshelf s : shelves) sb.append(s).append("\n");
        for (Rental r : rentals) sb.append("Прокат: ").append(r).append("\n");
        return sb.toString();
    }
}
