package org.example.pojoa.ej3.model;

import java.util.Arrays;
import java.util.Objects;

public class Book {

    private String isbn;
    private String title;
    private int year;
    private Autor[] autors;

    public Book(String sbn, String title, int year, Autor[] autors) {
        this.isbn = sbn;
        this.title = title;
        this.year = year;
        this.autors = autors;
    }
    public boolean hasAuthor(String nif){
        for (Autor autor : autors) {
            if (autor.getNif().equals(nif)) {
                return true;
            }
        }
        return false;
    }
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Autor[] getAutors() {
        return autors;
    }

    public void setAutors(Autor[] autors) {
        this.autors = autors;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return year == book.year && Objects.equals(isbn, book.isbn) && Objects.equals(title, book.title) && Objects.deepEquals(autors, book.autors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn, title, year, Arrays.hashCode(autors));
    }

    @Override
    public String toString() {
        return "Book{" +
                "sbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", year=" + year +
                ", autors=" + Arrays.toString(autors) +
                '}';
    }
}
