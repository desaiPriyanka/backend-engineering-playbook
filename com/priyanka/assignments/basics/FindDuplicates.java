package com.priyanka.assignments.basics;

import java.util.HashSet;

public class FindDuplicates {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 2, 5, 3};
        HashSet<Integer> duplicates = new HashSet<>();
        for (int i = 0; i < numbers.length; i++) {
            if (!duplicates.add(numbers[i])) {
                System.out.println("Duplicate found: " + numbers[i]);
            } 
        }   
    }
}
