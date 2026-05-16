package strategy1;

import java.io.*;

public class Strategy1Main {
    private static final String FILE = "library_strategy1.ser";

    public static void main(String[] args) {
        System.out.println("--- СТРАТЕГIЯ 1: Усi класи Serializable ---\n");

        // Create library
        Author shevchenko = new Author("Тарас", "Шевченко");
        Author franko = new Author("Iван", "Франко");
        Author ukrainka = new Author("Леся", "Українка");

        Bookshelf shelf = new Bookshelf("Українська класика");
        shelf.addBook(new Book("Кобзар", shevchenko, 1840));
        shelf.addBook(new Book("Захар Беркут", franko, 1883));
        shelf.addBook(new Book("Лiсова пiсня", ukrainka, 1911));

        Reader reader = new Reader("Олексiй", 1001);
        Library library = new Library();
        library.addShelf(shelf);
        library.addReader(reader);
        library.rentBook(shelf, "Кобзар", reader);

        System.out.println("[СТАН ДО СЕРIАЛIЗАЦIЇ]:");
        System.out.println(library);

        // Serialize
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(library);
            System.out.println("Успiшно збережено у файл: " + FILE + "\n");
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        // Deserialize
        Library restored;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))) {
            restored = (Library) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return;
        }

        System.out.println("[СТАН ПIСЛЯ ДЕСЕРIАЛIЗАЦIЇ]:");
        System.out.println(restored);
    }
}
