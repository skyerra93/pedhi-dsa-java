package com.example.dsa.arrays;

import java.util.Arrays;

public class MoveZeroes {

    public static void main(String[] args) {
        int[] numbers = {0, 3, 0, 5, 7};
        int nonZeroIndex = 0;

        for(int number : numbers){
            if(number != 0){
                numbers[nonZeroIndex] = number;
                nonZeroIndex++;
            }
        }
        while(nonZeroIndex < numbers.length){
            numbers[nonZeroIndex] = 0;
            nonZeroIndex++;
        }

        System.out.println(Arrays.toString(numbers));
    }
    }

