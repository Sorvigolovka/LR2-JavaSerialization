package strategy1;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    private String title;
    private Author author;
    private int year;

    public Book() {}
    public Book(String title, Author author, int year) {
        this.title = title; this.author = author; this.year = year;
    }
    public String getTitle() { return title; }
    public Author getAuthor() { return author; }
    @Override public String toString() { return "'" + title + "' (" + author + ", " + year + ")"; }
}

class Reader implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int cardNumber;

    public Reader() {}
    public Reader(String name, int cardNumber) { this.name = name; this.cardNumber = cardNumber; }
    public String getName() { return name; }
    @Override public String toString() { return name + " (квиток #" + cardNumber + ")"; }
}

class Bookshelf implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private List<Book> books = new ArrayList<>();

    public Bookshelf() {}
    public Bookshelf(String name) { this.name = name; }
    public void addBook(Book b) { books.add(b); }
    public Book removeBook(String title) {
        for (int i = 0; i < books.size(); i++)
            if (books.get(i).getTitle().equals(title)) return books.remove(i);
        return null;
    }
    @Override public String toString() {
        StringBuilder sb = new StringBuilder("Шафа '").append(name).append("', мiстить книг: ").append(books.size());
        for (Book b : books) sb.append("\n    Книга: [").append(b).append("]");
        return sb.toString();
    }
}

class Rental implements Serializable {
    private static final long serialVersionUID = 1L;
    private Book book;
    private Reader reader;
    private LocalDate date;

    public Rental() {}
    public Rental(Book book, Reader reader, LocalDate date) {
        this.book = book; this.reader = reader; this.date = date;
    }
    @Override public String toString() {
        return book.getTitle() + " видана читачу " + reader.getName() + " (" + date + ")";
    }
}

class Library implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Bookshelf> shelves = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    public void addShelf(Bookshelf s) { shelves.add(s); }
    public void addReader(Reader r) { readers.add(r); }
    public void rentBook(Bookshelf shelf, String title, Reader reader) {
        Book b = shelf.removeBook(title);
        if (b != null) rentals.add(new Rental(b, reader, LocalDate.now()));
    }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Bookshelf s : shelves) sb.append(s).append("\n");
        for (Rental r : rentals) sb.append("Прокат: ").append(r).append("\n");
        return sb.toString();
    }
}
