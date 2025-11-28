package com.practice.coding.L1.intarray.level1.java;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SeparateOddAndEven_Pr1 {
    public static void main(String[] args) {

                int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9};

                // Separate even numbers
                List<Integer> evens = Arrays.stream(numbers)
                        .filter(n -> n % 2 == 0)
                        .boxed()
                        .collect(Collectors.toList());

                // Separate odd numbers
                List<Integer> odds = Arrays.stream(numbers)
                        .filter(n -> n % 2 != 0)
                        .boxed()
                        .collect(Collectors.toList());

                System.out.println("Even Numbers: " + evens);
                System.out.println("Odd Numbers: " + odds);


    }
}
