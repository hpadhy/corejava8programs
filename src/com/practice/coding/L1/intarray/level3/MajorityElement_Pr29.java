package com.practice.coding.L1.intarray.level3;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MajorityElement_Pr29 {
    public static Optional<Integer> findMajorityElement(int[] nums) {
        if (nums == null || nums.length == 0) {
            return Optional.empty(); // No majority in empty array
        }

        int n = nums.length;

        // Count frequency of each element using Java 8 streams
        Map<Integer, Long> frequencyMap = Arrays.stream(nums)
                .boxed() // Convert int to Integer
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        // Find element with count > n/2
        return frequencyMap.entrySet().stream()
                .filter(entry -> entry.getValue() > n / 2)
                .map(Map.Entry::getKey)
                .findFirst();
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 1, 2, 2};

        Optional<Integer> majority = findMajorityElement(arr);

        if (majority.isPresent()) {
            System.out.println("Majority element: " + majority.get());
        } else {
            System.out.println("No majority element found.");
        }
    }
}
