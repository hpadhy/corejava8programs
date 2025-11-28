package com.practice.coding.L1.intarray.level2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class FindPairsWithGivenSum_Pr17 {
    public static void main(String[] args) {
        int[] input = {2, 4, 3, 3, 5, 1};
        int targetSum = 6;

// Using Java 8 Streams to find pairs
        List<int[]> pairs = new ArrayList<>();
        IntStream.range(0, input.length)
                .forEach(i -> IntStream.range(i + 1, input.length)
                        .filter(j -> input[i] + input[j] == targetSum)
                        .forEach(j -> pairs.add(new int[]{input[i], input[j]})));

// Print the pairs
        pairs.forEach(pair -> System.out.println(Arrays.toString(pair)));
    }
}
