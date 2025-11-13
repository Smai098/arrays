package org.example.pojoa.Ej5.readers;

import org.example.pojoa.Ej5.model.Apartment;
import org.example.pojoa.Ej5.model.Propietary;

import java.util.Scanner;

public class ApartmentReader {
    private final Scanner scanner;
    private final PropietaryReader propietaryReader;

    public ApartmentReader(Scanner scanner, PropietaryReader propietaryReader) {
        this.scanner = scanner;
        this.propietaryReader = propietaryReader;
    }
    public Apartment read(){
        System.out.println("Introduzca los datos del apartamento");

        System.out.println("Planta");
        int floor = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Puerta");
        String door = scanner.nextLine();

        System.out.println("CUantos propietarios hay?");
        int cantPropietaries = scanner.nextInt();
        scanner.nextLine();
        Propietary[] propietaries = new Propietary[cantPropietaries];
        for (int i = 0; i < propietaries.length; i++){
            propietaries[i] = propietaryReader.read();
        }
        return new Apartment(floor, propietaries, door);
    }
}
