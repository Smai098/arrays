package org.example.MethodArray;

import java.util.Scanner;

public class Ej4 {
    public static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {
        System.out.println("Porfavor, introduzca un array");
        arrayNums();
        reversArrayNumbers(arrayNums());
        print(reversArrayNumbers(arrayNums()));
        System.out.println("Porfavor, introduzca otro array");
        int[] nums2 = arrayNums();
        int[] revers2 = reversArrayNumbers(nums2);
        print(revers2);

    }

    public static int[] arrayNums() {
        System.out.println("Indique el tamaño del array");
        int cant = scanner.nextInt();
        scanner.nextLine();
        int[] numbers = new int[cant];
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Introduzca el numero " + i);
            numbers[i] = scanner.nextInt();
            scanner.nextLine();
        }
        return numbers;
    }

    public static int[] reversArrayNumbers(int[] nums) {
        int[] nums2 = arrayNums();
        for (int i = nums.length -1; i > nums.length; i--) {
            for (int o = 0; o < nums.length; o++) {
                nums2[o] = nums[i];
            }
        }
        return nums2;
    }

    public static int[] unionArray(int[] array1, int[] array2) {
        for (int i = 0; i < array1.length; i++){
            for (int o = 0; o < array2.length; o++){
                array1[i] = array1[i] + array2[o];
            }
        }
        return array1;
    }
    public static void print(int[] arrayEjems) {
        for (int i = 0; i < arrayEjems.length; i++) {
            System.out.println("El numero " + i + " del array es: " + arrayEjems[i]);
        }
    }
}