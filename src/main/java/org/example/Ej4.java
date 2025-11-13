package org.example;

import java.util.Scanner;

public class Ej4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Cuantos nombres desea meter?");
        int cant = scanner.nextInt();
        scanner.nextLine();

        String[] noms = new String[cant];

        for (int i = 0; i < cant; i++){
            System.out.println("Introduzca el nombre: " + i);
            noms[i] = scanner.nextLine();
        }
        for (int i =0; i < cant; i++)
        System.out.println("el nombre " + i + " fue: " + noms[i]);

        }
    }

