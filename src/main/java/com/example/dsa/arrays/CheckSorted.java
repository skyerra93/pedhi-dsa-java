package com.example.dsa.arrays;

public class CheckSorted {
    public static void main(String[] args) {
        int[] numbers = {2, 5, 7, 9, 12};
        boolean sorted = true;
        for (int i = 0; i < numbers.length - 1; i++) {
            if (numbers[i] > numbers[i + 1]) {
                sorted = false;
                break;
            }
        }

        System.out.println("Is sorted: " + sorted);
    }
    }
