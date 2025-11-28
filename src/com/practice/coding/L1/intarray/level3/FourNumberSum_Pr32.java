package com.practice.coding.L1.intarray.level3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FourNumberSum_Pr32 {
    public static List<List<Integer>> fourSum(List<Integer> nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.size() < 4) {
            return result; // Not enough numbers
        }

        // Sort to handle duplicates and use two-pointer approach
        List<Integer> sorted = nums.stream().sorted().collect(Collectors.toList());
        int n = sorted.size();

        for (int i = 0; i < n - 3; i++) {
            // Skip duplicate values for i
            if (i > 0 && sorted.get(i).equals(sorted.get(i - 1))) continue;

            for (int j = i + 1; j < n - 2; j++) {
                // Skip duplicate values for j
                if (j > i + 1 && sorted.get(j).equals(sorted.get(j - 1))) continue;

                int left = j + 1;
                int right = n - 1;

                while (left < right) {
                    long sum = (long) sorted.get(i) + sorted.get(j) + sorted.get(left) + sorted.get(right);

                    if (sum == target) {
                        result.add(Arrays.asList(sorted.get(i), sorted.get(j), sorted.get(left), sorted.get(right)));

                        // Skip duplicates for left and right
                        while (left < right && sorted.get(left).equals(sorted.get(left + 1))) left++;
                        while (left < right && sorted.get(right).equals(sorted.get(right - 1))) right--;

                        left++;
                        right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 0, -1, 0, -2, 2, 2);
        int target = 0;

        List<List<Integer>> quadruplets = fourSum(numbers, target);

        if (quadruplets.isEmpty()) {
            System.out.println("No quadruplets found.");
        } else {
            System.out.println("Quadruplets summing to " + target + ":");
            quadruplets.forEach(System.out::println);
        }
    }
}