package org.example;

public class Ej3 {
    public static void main(String[] args) {

        int[] nums = {4, 8, 9, 1};
        int sum = 0;
        for (int number: nums){
            sum = sum + number;
        }
        System.out.println("La suma de todos los valores es: " + sum);
    }
}
