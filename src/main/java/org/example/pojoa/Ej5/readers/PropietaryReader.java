package org.example.pojoa.Ej5.readers;

import org.example.pojoa.Ej4.model.Client;
import org.example.pojoa.Ej5.model.Propietary;

import java.util.Scanner;

public class PropietaryReader {
    private final Scanner scanner;

    public PropietaryReader(Scanner scanner){
        this.scanner = scanner;
    }
    public Propietary read(){
        System.out.println("Introduzca los datos del propietario");

        System.out.println("NIF");
        String nif = scanner.nextLine();

        System.out.println("Nombre");
        String name = scanner.nextLine();

        System.out.println("Apellido");
        String surName = scanner.nextLine();

        return new Propietary(nif, name, surName);
    }
}
