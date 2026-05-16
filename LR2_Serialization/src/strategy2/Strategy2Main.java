package strategy2;

import java.io.*;

public class Strategy2Main {
    private static final String FILE = "library_strategy2.ser";

    public static void main(String[] args) {
        System.out.println("--- СТРАТЕГIЯ 2: Часткова серiалiзацiя (transient) ---\n");

        Author kostenko = new Author("Лiна", "Костенко");
        Bookshelf shelf = new Bookshelf("Класика");
        shelf.addBook(new Book("Маруся Чурай", kostenko, 1979));

        Reader reader = new Reader("Iгор", 2001);
        Library library = new Library();
        library.addShelf(shelf);
        library.addReader(reader);
        library.rentBook(shelf, "Маруся Чурай", reader);

        System.out.println("[СТАН ДО СЕРIАЛIЗАЦIЇ]:");
        System.out.println(library);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(library);
            System.out.println("Успiшно збережено у файл: " + FILE + "\n");
        } catch (IOException e) { e.printStackTrace(); return; }

        Library restored;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))) {
            restored = (Library) ois.readObject();
        } catch (IOException | ClassNotFoundException e) { e.printStackTrace(); return; }

        System.out.println("[СТАН ПIСЛЯ ДЕСЕРIАЛIЗАЦIЇ]:");
        System.out.println(restored);
    }
}
