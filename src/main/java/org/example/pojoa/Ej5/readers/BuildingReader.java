package org.example.pojoa.Ej5.readers;

import org.example.pojoa.Ej5.model.Apartment;
import org.example.pojoa.Ej5.model.Building;

import java.util.Scanner;

public class BuildingReader {
    private final Scanner scanner;
    private final ApartmentReader apartmentReader;

    public BuildingReader(Scanner scanner, ApartmentReader apartmentReader) {
        this.scanner = scanner;
        this.apartmentReader = apartmentReader;
    }
    public Building read(){
        System.out.println("Introduzca los datos del edificio");

        System.out.println("Direccion");
        String direction = scanner.nextLine();

        System.out.println("Municipio");
        String munic = scanner.nextLine();

        System.out.println("Cuantos apartamentos hay?");
        int cantApartments = scanner.nextInt();
        scanner.nextLine();
        Apartment[] apartments = new Apartment[cantApartments];
        for (int i = 0; i < apartments.length; i++){
            apartments[i] = apartmentReader.read();
        }
        return new Building(direction, munic, apartments);
    }
}
