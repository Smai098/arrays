package org.example.MethodArray;

import java.util.Scanner;

public class Ej3 {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int[] numbers = nums();
        double result = media(numbers);

        System.out.println("El resultado de la media es: " + result);
    }

    public static int askSize() {
        int cant;
        System.out.println("Introduzca un numero entero");
        cant = scanner.nextInt();
        scanner.nextLine();
        while (cant < 0) {
            System.out.println("El numero tiene que ser positivo");
            cant = scanner.nextInt();
            scanner.nextLine();
        }
        return cant;
    }

    public static int[] nums() {
        int number = askSize();
        int[] ejems = new int[number];
        for (int i = 0; i < ejems.length; i++) {
            System.out.println("Introduzca el numero " + i);
            ejems[i] = scanner.nextInt();
            scanner.nextLine();
        }
        return ejems;
    }

    public static double media(int[] numbers) {
        double media = 0;
        for (int sum : numbers) {
            media = media + sum;
        }
        return media / numbers.length;
    }

}
