package org.example.pojoa.ej3.readers;

import org.example.pojoa.ej3.model.Book;
import org.example.pojoa.ej3.model.Library;

import java.util.Scanner;

public class LibraryReader {
    private final Scanner scanner;
    private final BookReader bookReader;

    public LibraryReader(Scanner scanner, BookReader bookReader) {
        this.scanner = scanner;
        this.bookReader = bookReader;
    }

    public Library read() {
        System.out.println("Introduzca los datos de la biblioteca");

        System.out.println("Nombre");
        String name = scanner.nextLine();

        System.out.println("Cuantos libros tiene dentro");
        int cantBooks = scanner.nextInt();
        scanner.nextLine();
        Book[] books = new Book[cantBooks];
        for (int i = 0; i < books.length; i++) {
            books[i] = bookReader.read();
        }
        return new Library(books, name);
    }
}
