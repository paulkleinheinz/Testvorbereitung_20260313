package KI_Beispiel;

import java.util.Objects;

public class Book implements Comparable<Book> {

    private String title;
    private String autor;
    private int year;
    private String isbn;

    public Book(String title,String author,int year,String isbn){
        this.title = title;
        this.autor = author;
        this.year = year;
        this.isbn = isbn;
    }

    public Book(){

    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return autor;
    }

    public void setAuthor(String autor) {
        this.autor = autor;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return book.isbn == isbn;
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public int compareTo(Book o) {
        return title.compareTo(o.title);
    }

    @Override
    public String toString() {
        return title + " - " + autor + " (" + year + "), " + "ISBN: " + isbn;

    }
}
