package org.example.pojoa.Ej6.readers;

import java.util.Scanner;

public class AerolineReader {
    private final Scanner scanner;
    private final FlightReader flightReader;

    public AerolineReader(Scanner scanner, FlightReader flightReader) {
        this.scanner = scanner;
        this.flightReader = flightReader;
    }
}
