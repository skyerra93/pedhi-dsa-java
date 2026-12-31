package com.example.dsa.arrays;

import java.util.Arrays;

public class PrefixSum {

    public static void main(String[] args) {
    int[] numbers = {3, 5, 7, 2};
    int[] prefix = new int[numbers.length];

    prefix[0] = numbers[0];

     for (int i = 1; i < numbers.length; i++) {
        prefix[i] = prefix[i - 1] + numbers[i];
    }

    int left = 1;
    int right = 3;
    int rangeSum = prefix[right] - prefix[left - 1];

        System.out.println("Numbers: " + Arrays.toString(numbers));
        System.out.println("Prefix sum: " + Arrays.toString(prefix));
        System.out.println("Range sum: " + rangeSum);
}
}
