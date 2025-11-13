package org.example.MethodArray;

public class Ej1 {
    public static void main(String[] args) {
        int[] realNums = {1, 3, 5, 0};
        print(realNums);
    }

    public static int numMax(int[] nums) {
        int cont = 1;
        for (int i = 0; i < nums.length; i++) {
            if (cont < nums[i]) {
                cont = nums[i];
            }
        }
        return cont;
    }

    public static void print(int[] nums) {
        numMax(nums);
        System.out.println("El maximo es: " + numMax(nums));
    }

}
