package com.priyanka.assignments.basics;

import java.util.HashMap;

public class FirstNonRepeatingElement {
    public static void main(String[] args) {
        int[] numbers = {4, 5, 1, 2, 1, 5, 4};
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            frequencyMap.put(numbers[i], frequencyMap.getOrDefault(numbers[i], 0) + 1);
        }
        for (int i = 0; i < numbers.length; i++) {
            if (frequencyMap.get(numbers[i]) == 1) {
                System.out.println("First non-repeating element: " + numbers[i]);
                return;
            }
        }
        System.out.println("No non-repeating element found.");
    }
    
}
