package org.example.pojoa.ej3.readers;

import org.example.pojoa.ej3.model.Autor;

import java.util.Scanner;

public class AutorReader {
    private final Scanner scanner;

    public AutorReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public Autor read(){
        System.out.println("Introduzca los datos del autor");

        System.out.println("Nombre");
        String name = scanner.nextLine();

        System.out.println("Apellidos");
        String surname = scanner.nextLine();

        System.out.println("NIF");
        String nif = scanner.nextLine();

        Autor autor = new Autor(name, surname, nif);
        return autor;
    }
}


