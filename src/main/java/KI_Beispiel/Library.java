package KI_Beispiel;

import javax.imageio.IIOException;
import java.io.*;
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book b) {
        if (books.contains(b)) {
            return;
        }
        books.add(b);
    }

    public void removeBook(Book b) {
        books.remove(b);
    }

    public ArrayList<Book> findBooks(String title){

        ArrayList<Book> found = new ArrayList<Book>();

        for(Book b: books){

            if(b.getTitle().indexOf("Der Alchemist") >= 0){
                found.add(b);
            }
        }

        return found;
    }

    public void sortBooks(){
        books.sort(null);
    }

    public void printAllBooks(){
        for(Book b: books){
            System.out.println(b.toString());
        }
    }

    private String exportCSV(){
        StringBuilder stringBuilder = new StringBuilder();
        for (Book b: books){
            stringBuilder.append(b.getTitle()+";"+b.getAuthor()+";"+b.getYear()+";"+b.getIsbn()+"\n");
        }
        return stringBuilder.toString();
    }

    public void saveToFile(String filename) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(filename));
        bufferedWriter.write(exportCSV());
        bufferedWriter.close();
    }

    public void loadFromFile(String filename) throws IOException{
        BufferedReader bufferedReader = new BufferedReader(new FileReader(filename));

        String line;
        while((line = bufferedReader.readLine()) != null){
            String[] parts = line.split(";");
            String title = parts[0];
            String author = parts[1];
            int year = Integer.parseInt(parts[2]);
            String isbn = parts[3];
            addBook(new Book(title, author, year, isbn));
        }

        bufferedReader.close();
    }
}