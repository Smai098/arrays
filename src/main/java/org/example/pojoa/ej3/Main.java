package org.example.pojoa.ej3;

import org.example.pojoa.ej3.model.Book;
import org.example.pojoa.ej3.model.Library;
import org.example.pojoa.ej3.readers.AutorReader;
import org.example.pojoa.ej3.readers.BookReader;
import org.example.pojoa.ej3.readers.LibraryReader;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AutorReader autorReader = new AutorReader(scanner);
        BookReader bookReader = new BookReader(scanner, autorReader);
        LibraryReader libraryReader = new LibraryReader(scanner, bookReader);

        Library library = libraryReader.read();

        if (library.hasBook("001")){
            System.out.println(library.findBook("001"));
        }

    }
}
