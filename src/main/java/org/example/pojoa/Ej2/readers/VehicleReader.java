package org.example.pojoa.Ej2.readers;


import org.example.pojoa.Ej2.model.Vehicle;
import org.example.pojoa.Ej2.model.VehicleType;

import java.util.Scanner;

public class VehicleReader {
    private final Scanner scanner;

    public VehicleReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public Vehicle read() {
        System.out.println("Introduce los datos del vehiculo");

        VehicleType vehicleType = null;
        do {
            System.out.println("Tipo de vehiculo");
            System.out.println("1.Moto");
            System.out.println("2.Coche");
            System.out.println("3.Camion");
            int index = scanner.nextInt();
            scanner.nextLine();
            if (index == 1) {
                vehicleType = vehicleType.Motorbike;
            } else if (index == 2) {
                vehicleType = vehicleType.Car;

            } else if (index == 3) {
                vehicleType = vehicleType.Truck;

            } else {
                System.out.println("Opcion invalida");
            }
        } while (vehicleType == null);

        System.out.println("Maxima velocidad");
        String maxSpeed = scanner.nextLine();
        scanner.nextLine();

        System.out.println("Color");
        String color = scanner.nextLine();

        System.out.println("Matricula");
        String tuition = scanner.nextLine();

        return new Vehicle(
                vehicleType,
                tuition,
                maxSpeed,
                color
        );
    }
}
