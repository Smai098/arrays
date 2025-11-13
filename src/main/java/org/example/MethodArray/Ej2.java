package org.example.MethodArray;

public class Ej2 {
    public static void main(String[] args) {
        int[] realNums = {1, 3, 5, 0};
        print(realNums);
    }
    public static int sumat(int[] nums){
        int numSum = 0;
        for (int num : nums){
            numSum = numSum + num;
        }
        return numSum;
    }
    public static void print(int[] nums){
        sumat(nums);
        System.out.println("La suma de todos los caracteres es: " + sumat(nums));
    }
}
