package com.priyanka.assignments.basics;

public class ReveseSingleArray {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        int n = numbers.length;

        System.out.println("Original array:");
        for (int i = 0; i < n; i++) {
            System.out.print(numbers[i] + " ");
        }

        // Reverse the array
        for (int i=0; i < n / 2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[n - 1 - i];
            numbers[n - 1 - i] = temp;
        }
        System.out.println("\nReversed array:");
        for (int i = 0; i < n; i++) {
            System.out.print(numbers[i] + " ");
        }
    }
    
}
