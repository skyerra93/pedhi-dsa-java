package com.example.dsa.arrays;

public class SmallestNumber {
    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 2, 8, 1};
        int smallestNumber = findSmallestNumber(arr);
        System.out.println("The smallest number in the array is: " + smallestNumber);
    }

    public static int findSmallestNumber(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }

        int smallest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        return smallest;
    }
}
