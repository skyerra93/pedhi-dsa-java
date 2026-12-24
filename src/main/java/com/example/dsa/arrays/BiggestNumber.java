package com.example.dsa.arrays;

public class BiggestNumber {

    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 2, 8, 1};
        int biggestNumber = findBiggestNumber(arr);
        System.out.println("The biggest number in the array is: " + biggestNumber);
    }

    public static int findBiggestNumber(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }

        int biggest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > biggest) {
                biggest = arr[i];
            }
        }
        return biggest;
    }
}
