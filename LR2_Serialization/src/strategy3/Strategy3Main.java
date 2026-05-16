package strategy3;

import java.io.*;

public class Strategy3Main {
    private static final String FILE = "library_strategy3.ser";

    public static void main(String[] args) {
        System.out.println("--- СТРАТЕГIЯ 3: Повний контроль через Externalizable ---\n");

        Author pidmohylnyi = new Author("Валер'ян", "Пiдмогильний");
        Bookshelf shelf = new Bookshelf("Український модернiзм");
        shelf.addBook(new Book("Мiсто", pidmohylnyi, 1928));

        Reader reader = new Reader("Олена", 3001);
        Library library = new Library();
        library.addShelf(shelf);
        library.addReader(reader);
        library.rentBook(shelf, "Мiсто", reader);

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
