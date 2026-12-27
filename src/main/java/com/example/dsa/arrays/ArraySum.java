package com.example.dsa.arrays;

public class ArraySum {

    public static void main(String[] args){

        int[] numbers = {3,5,7,2,8,1};
        int sum =0;
        int evenCount = 0;
        int oddCount = 0;
        for(int i=0;i<numbers.length;i++){
            sum+=numbers[i];
            if (numbers[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("The sum of the array is: " +sum);

        double average = (double) sum / numbers.length;
        System.out.println("The average of the array is: " + average);
        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);

    }
}
