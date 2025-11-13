package org.example.pojoa.Ej6.readers;

import org.example.pojoa.Ej6.model.Flght;
import org.example.pojoa.Ej6.model.Passajer;

import java.util.Scanner;

public class FlightReader {
    private final Scanner scanner;
    private final PassajerReader passajerReader;

    public FlightReader(Scanner scanner, PassajerReader passajerReader) {
        this.scanner = scanner;
        this.passajerReader = passajerReader;
    }
    public Flght read(){
        System.out.println("Introduzca los datos del vuelo");

        System.out.println("Numero");
        int numF = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Origen");
        String origin = scanner.nextLine();

        System.out.println("Destino");
        String destination = scanner.nextLine();

        System.out.println("Puerta");
        String door = scanner.nextLine();

        System.out.println("Cuantos pasajeros lleva?");
        int cantPassajers = scanner.nextInt();
        scanner.nextLine();
        Passajer[] passajers = new Passajer[cantPassajers];
        for (int i = 0; i< passajers.length; i++){
            passajers[i] = passajerReader.read();
        }
        return new Flght(numF, origin, destination, door, passajers);
    }
}
