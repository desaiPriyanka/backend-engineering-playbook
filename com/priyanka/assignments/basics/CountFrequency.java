package com.priyanka.assignments.basics;

import java.util.HashMap;

public class CountFrequency {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 2, 4, 3, 5};
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            frequencyMap.put(numbers[i], frequencyMap.getOrDefault(numbers[i], 0) + 1);
        }
        System.out.println("Frequency of numbers: " + frequencyMap);
    }   
}
