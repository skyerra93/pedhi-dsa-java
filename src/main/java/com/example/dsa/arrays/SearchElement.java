package com.example.dsa.arrays;

public class SearchElement {
    public static void main(String[] args) {
        int[] numbers = {3, 5, 7, 2, 8, 1, 7};
        int target = 7;
        int foundIndex = -1;
        int count =0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                if (foundIndex == -1) {
                    foundIndex = i;
                }
                count++;
            }
        }
        System.out.println("Element found at index: " + foundIndex);
        System.out.println("Element found " + count + " times.");
    }
}
