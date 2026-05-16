package strategy3;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class Author implements Externalizable {
    private String firstName;
    private String lastName;
    public Author() {}
    public Author(String firstName, String lastName) { this.firstName = firstName; this.lastName = lastName; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    @Override public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(firstName); out.writeUTF(lastName);
    }
    @Override public void readExternal(ObjectInput in) throws IOException {
        firstName = in.readUTF(); lastName = in.readUTF();
    }
    @Override public String toString() { return firstName + " " + lastName; }
}

class Book implements Externalizable {
    private String title;
    private Author author;
    private int year;
    public Book() {}
    public Book(String title, Author author, int year) { this.title = title; this.author = author; this.year = year; }
    public String getTitle() { return title; }
    public Author getAuthor() { return author; }
    public int getYear() { return year; }

    @Override public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(title); out.writeObject(author); out.writeInt(year);
    }
    @Override public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        title = in.readUTF(); author = (Author) in.readObject(); year = in.readInt();
    }
    @Override public String toString() { return "'" + title + "' (" + author + ", " + year + ")"; }
}

class Reader implements Externalizable {
    private String name;
    private int cardNumber;
    public Reader() {}
    public Reader(String name, int cardNumber) { this.name = name; this.cardNumber = cardNumber; }
    public String getName() { return name; }
    public int getCardNumber() { return cardNumber; }

    @Override public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(name); out.writeInt(cardNumber);
    }
    @Override public void readExternal(ObjectInput in) throws IOException {
        name = in.readUTF(); cardNumber = in.readInt();
    }
    @Override public String toString() { return name + " (квиток #" + cardNumber + ")"; }
}

class Bookshelf implements Externalizable {
    private String name;
    private List<Book> books;
    public Bookshelf() { books = new ArrayList<>(); }
    public Bookshelf(String name) { this.name = name; this.books = new ArrayList<>(); }
    public void addBook(Book b) { books.add(b); }

    public Book removeBook(String title) {
        for (int i = 0; i < books.size(); i++)
            if (books.get(i).getTitle().equals(title)) return books.remove(i);
        return null;
    }

    @Override public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(name);
        out.writeInt(books.size());
        for (Book b : books) out.writeObject(b);
    }
    @Override public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        name = in.readUTF();
        int size = in.readInt();
        books = new ArrayList<>();
        for (int i = 0; i < size; i++) books.add((Book) in.readObject());
    }
    @Override public String toString() {
        StringBuilder sb = new StringBuilder("Шафа '").append(name).append("', мiстить книг: ").append(books.size());
        for (Book b : books) sb.append("\n    Книга: [").append(b).append("]");
        return sb.toString();
    }
}

class Rental implements Externalizable {
    private Book book;
    private Reader reader;
    private LocalDate date;
    public Rental() {}
    public Rental(Book book, Reader reader, LocalDate date) { this.book = book; this.reader = reader; this.date = date; }

    @Override public void writeExternal(ObjectOutput out) throws IOException {
        out.writeObject(book); out.writeObject(reader); out.writeUTF(date.toString());
    }
    @Override public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        book = (Book) in.readObject(); reader = (Reader) in.readObject(); date = LocalDate.parse(in.readUTF());
    }
    @Override public String toString() {
        return book.getTitle() + " видана читачу " + reader.getName() + " (" + date + ")";
    }
}

class Library implements Externalizable {
    private List<Bookshelf> shelves;
    private List<Reader> readers;
    private List<Rental> rentals;
    public Library() { shelves = new ArrayList<>(); readers = new ArrayList<>(); rentals = new ArrayList<>(); }
    public void addShelf(Bookshelf s) { shelves.add(s); }
    public void addReader(Reader r) { readers.add(r); }
    public void rentBook(Bookshelf shelf, String title, Reader reader) {
        Book b = shelf.removeBook(title);
        if (b != null) rentals.add(new Rental(b, reader, LocalDate.now()));
    }

    @Override public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(shelves.size()); for (Bookshelf s : shelves) out.writeObject(s);
        out.writeInt(readers.size()); for (Reader r : readers) out.writeObject(r);
        out.writeInt(rentals.size()); for (Rental r : rentals) out.writeObject(r);
    }
    @Override public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        int n = in.readInt(); shelves = new ArrayList<>(); for (int i = 0; i < n; i++) shelves.add((Bookshelf) in.readObject());
        n = in.readInt(); readers = new ArrayList<>(); for (int i = 0; i < n; i++) readers.add((Reader) in.readObject());
        n = in.readInt(); rentals = new ArrayList<>(); for (int i = 0; i < n; i++) rentals.add((Rental) in.readObject());
    }
    @Override public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Bookshelf s : shelves) sb.append(s).append("\n");
        for (Rental r : rentals) sb.append("Прокат: ").append(r).append("\n");
        return sb.toString();
    }
}
