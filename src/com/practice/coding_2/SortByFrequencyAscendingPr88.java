package com.practice.coding_2;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SortByFrequencyAscendingPr88 {
    public static void main(String[] args) {
        {

            // Example input array
            Integer[] arr = {4, 5, 6, 5, 4, 3, 2, 2, 2,2,2, 6};


            // Step 1: Count frequency of each element
            Map<Integer, Long> frequencyMap = Arrays.stream(arr)
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

            // Step 2: Sort by frequency (ascending), then by value (ascending)
            List<Integer> sortedList1 = Arrays.stream(arr)
                    .sorted(Comparator
                            .comparingLong((Integer num) -> frequencyMap.get(num)) // frequency ascending
                            .thenComparingInt(num -> num)) // value ascending if same frequency
                    .collect(Collectors.toList());


            System.out.println(sortedList1);

        }
    }
}