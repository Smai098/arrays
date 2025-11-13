package org.example.pojoa.ej3.readers;

import org.example.pojoa.ej3.model.Autor;
import org.example.pojoa.ej3.model.Book;

import java.util.Scanner;

public class BookReader {
    private final Scanner scanner;
    private final AutorReader autorReader;

    public BookReader(Scanner scanner, AutorReader autorReader) {
        this.scanner = scanner;
        this.autorReader = autorReader;
    }

    public Book read() {
        System.out.println("Introduzca los datos del libro");

        System.out.println("ISB");
        String isb = scanner.nextLine();

        System.out.println("Titulo");
        String title = scanner.nextLine();

        System.out.println("Año");
        int year = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Autor");
        System.out.println("Cuantos autores tiene?");
        int cantAuthors = scanner.nextInt();
        scanner.nextLine();
        Autor[] autors = new Autor[cantAuthors];
        for (int i = 0; i < autors.length; i++) {
            autors[i] = autorReader.read();
        }


        return new Book(
                isb,
                title,
                year,
                autors
        );

    }
}
