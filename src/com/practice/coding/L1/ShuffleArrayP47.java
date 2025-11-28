package com.practice.coding.L1;

import java.util.Arrays;
import java.util.Random;

public class ShuffleArrayP47 {
    public static void shuffle(int[] array) {
        if (array == null || array.length <= 1) {
            return; // Nothing to shuffle
        }

        Random random = new Random();
        for (int i = array.length - 1; i > 0; i--) {
            // Pick a random index from 0 to i
            int j = random.nextInt(i + 1);

            // Swap array[i] with array[j]
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    public static void main(String[] args) {
        // Example array
        int[] numbers = {1, 2, 3, 4, 5, 6, 7};

        System.out.println("Original array: " + Arrays.toString(numbers));

        // Shuffle the array
        shuffle(numbers);

        System.out.println("Shuffled array: " + Arrays.toString(numbers));

    }
}