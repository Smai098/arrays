package org.example.pojoa.Ej6.readers;

import org.example.pojoa.Ej6.model.Passajer;

import java.util.Scanner;

public class PassajerReader {
    private final Scanner scanner;

    public PassajerReader(Scanner scanner) {
        this.scanner = scanner;
    }
    public Passajer read(){
        System.out.println("Introduzca los datos del pasajero");

        System.out.println("NIF");
        String nif = scanner.nextLine();

        System.out.println("Nombre");
        String name = scanner.nextLine();

        System.out.println("Apellido");
        String surName = scanner.nextLine();

        System.out.println("Asiento");
        String seat = scanner.nextLine();

        return new Passajer(nif, name, surName, seat);
    }
}
