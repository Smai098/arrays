package org.example.pojoa.Ej2.readers;

import org.example.pojoa.Ej2.model.Garage;
import org.example.pojoa.Ej2.model.Vehicle;

import java.util.Scanner;

public class GarageReader {
    private final Scanner scanner;
    private final VehicleReader vehicleReader;

    public GarageReader(Scanner scanner, VehicleReader vehicleReader) {
        this.scanner = scanner;
        this.vehicleReader = vehicleReader;
    }

    public Garage read(){
        System.out.println("Introduzca los datos del Garage");
        System.out.println("Nombre");
        String name = scanner.nextLine();

        System.out.println("Direccion");
        String direction = scanner.nextLine();

        System.out.println("Cuantos vehiculos en su interior");
        int numVehicles = scanner.nextInt();
        scanner.nextLine();
        Vehicle[] vehicles = new Vehicle[numVehicles];
        for (int i = 0; i < vehicles.length; i++){
            vehicles[i] = vehicleReader.read();

        }
        return new Garage(name, direction, vehicles);
    }
}
