package org.example.menumethodarray;

import javax.swing.*;
import java.util.Scanner;

public class Ej1 {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        menOption();
    }

    public static int menu() {
        int option;
        System.out.println("Eliga una opcion");
        System.out.println("1.Maximo");
        System.out.println("2.Minimo");
        System.out.println("3.Media");
        System.out.println("4.Salir");
        option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }

    public static void menOption() {
        int option;
        do {
            option = menu();
            if (option == 1) {
                runMax();
            }
            else if (option == 2) {
                runMin();
            }
            else if (option == 3) {
                runMedia();
            }else if (option != 4){
                System.out.println("Introduzca un numero del 1 a 4 por favor.");
            }
        } while (option != 4);

    }

    public static int maxi(int[] nums) {
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            while (max < nums[i]) {
                max = nums[i];
            }
        }
        return max;
    }

    public static int askCant() {
        int cant;
        System.out.println("Por favor introduzca un número entero");
        cant = scanner.nextInt();
        scanner.nextLine();
        return cant;
    }

    public static int[] array() {
        int cant = askCant();
        int[] nums = new int[cant];
        for (int i = 0; i < nums.length; i++) {
            System.out.println("Introduzca el número " + i + ":");
            nums[i] = scanner.nextInt();
            scanner.nextLine();
        }
        return nums;
    }

    public static void runMax() {
        int max = maxi(array());
        System.out.println("El maximo es: " + max);
    }

    public static int mini(int[] nums) {
        int min = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
            }
        }
        return min;
    }

    public static void runMin() {
        int min = mini(array());
        System.out.println("El minimo es: " + min);
    }

    public static double medi(int[] nums) {
        int sum = 0;
        int media;
        for (int num : nums) {
            sum = sum + num;
        }
        media = sum / nums.length;
        return media;
    }

    public static void runMedia() {
        double media = medi(array());
        System.out.println("La media es: " + media);
    }
}

