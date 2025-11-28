package com.practice.coding.L1.intarray.level1.java;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CommonElementBetweenArrays_Pr14 {
    public static Set<Integer> findCommonElements(int[] arr1, int[] arr2) {
        // Handle null or empty arrays
        if (arr1 == null || arr2 == null || arr1.length == 0 || arr2.length == 0) {
            return Collections.emptySet();
        }

        // Convert second array to a Set for O(1) lookups
        Set<Integer> set2 = IntStream.of(arr2).boxed().collect(Collectors.toSet());

        // Filter arr1 elements that are present in arr2's set
        return IntStream.of(arr1)
                .filter(set2::contains)
                .boxed()
                .collect(Collectors.toSet()); // Collect to Set to avoid duplicates
    }

    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5, 5, 6};
        int[] array2 = {4, 5, 6, 7, 8, 5};

        Set<Integer> common = findCommonElements(array1, array2);

        if (common.isEmpty()) {
            System.out.println("No common elements found.");
        } else {
            System.out.println("Common elements: " + common);
        }
    }
}
