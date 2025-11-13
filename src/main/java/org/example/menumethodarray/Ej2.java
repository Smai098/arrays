package org.example.menumethodarray;

import java.util.Scanner;

public class Ej2 {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        optionMenu();;
    }
    public static int menu(){
        int option;
        System.out.println("Escoja una opcion");
        System.out.println("1.Sumar");
        System.out.println("2.Duplicar");
        System.out.println("3.Salir");
        option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }
    public static void optionMenu(){
        int option;
        do {
            option = menu();
            if (option == 1){
                playSum();
            }else if (option == 2){
                playDuplic();
            }else if (option != 3){
                System.out.println("Introduzca un numero de las opciones");
            }

        }while (option != 3);
    }
    public static int askNumber(){
        int num;
        System.out.println("Introduzca un numero entero positivo");
        num = scanner.nextInt();
        scanner.nextLine();
        return num;
    }
    public static int[] askArray(){
        int cant = askNumber();
        int [] numbers = new int [cant];
        for (int i = 0; i < numbers.length; i++){
            System.out.println("Introduzca el numero " + i);
            numbers[i] = scanner.nextInt();
            scanner.nextLine();
        }
        return numbers;
    }
    public static int sumArray(int[] nums){
        int suma = 0;
        for (int num : nums){
            suma = suma + num;
        }
        return suma;
    }
    public static void playSum(){
        int num = sumArray(askArray());
        System.out.println("El resultado es: " + num);
    }
    public static int [] duplic(int[] nums){
        for (int i = 0; i < nums.length; i++){
            nums[i] = nums[i] *2;
        }
        return nums;
    }
    public static void playDuplic(){
        int[] numsDuplicated = duplic(askArray());
        for (int i = 0; i < numsDuplicated.length; i++){
            System.out.println("El numero " + i + " del array seria: " + numsDuplicated[i]);
        }
    }
}
