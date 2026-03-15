package KI_Beispiel;

public class Main {
    public static void main(String[] args) throws Exception {

        // Bibliothek erstellen und Bücher hinzufügen
        Library bib = new Library();
        bib.addBook(new Book("Der Hobbit", "J.R.R. Tolkien", 1937, "978-1234567890"));
        bib.addBook(new Book("Harry Potter", "J.K. Rowling", 1997, "978-9876543210"));

        // In Datei speichern
        bib.saveToFile("books.txt");

        // Neue Bibliothek aus Datei laden und ausgeben
        Library bib2 = new Library();
        bib2.loadFromFile("books.txt");
        bib2.printAllBooks();

    }
}
