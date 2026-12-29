package com.example.dsa.arrays;

import java.util.Arrays;

public class ReverseArray {

    public static void main(String[] args) {

        int[] numbers = {3, 5, 7, 2, 8, 1};
        int left = 0;
        int right = numbers.length-1;
        while(left < right) {
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;
            left++;
            right--;
        }
        // Print the reversed array
        System.out.println("Reversed array: " + Arrays.toString(numbers));
    }
}
