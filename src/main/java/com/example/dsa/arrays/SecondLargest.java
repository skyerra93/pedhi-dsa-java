package com.example.dsa.arrays;

public class SecondLargest {

    public static void main(String[] args) {

        int [] numbers = {3, 9, 5, 9, 7};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int number : numbers){
            if(number > largest){
                secondLargest = largest;
                largest = number;
            }else if(number > secondLargest && number != largest){
                secondLargest = number;
            }
        }

        System.out.println("Largest: " + largest);
        System.out.println("Second largest: " + secondLargest);
    }
}
