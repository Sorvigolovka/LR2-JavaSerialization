package model;

import java.util.ArrayList;
import java.util.List;

public class Bookshelf {
    private String name;
    private List<Book> books;

    public Bookshelf() {
        this.books = new ArrayList<>();
    }

    public Bookshelf(String name) {
        this.name = name;
        this.books = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> books) { this.books = books; }

    public void addBook(Book book) {
        books.add(book);
    }

    public Book removeBook(String title) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().equals(title)) {
                return books.remove(i);
            }
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Шафа '").append(name).append("', мiстить книг: ").append(books.size());
        for (Book b : books) {
            sb.append("\n    Книга: [").append(b).append("]");
        }
        return sb.toString();
    }
}
