package com.practice.coding.L1.intarray.Level6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class TripletSumFinderPr62 {
    public static List<List<Integer>> findTriplets(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();

        if (nums == null || nums.length < 3) {
            return result; // Not enough elements for a triplet
        }

        Arrays.sort(nums); // Sort array for two-pointer approach

        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicate values for the first element
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == target) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // Skip duplicates for left pointer
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    // Skip duplicates for right pointer
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    left++;
                    right--;
                } else if (sum < target) {
                    left++; // Increase sum
                } else {
                    right--; // Decrease sum
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array elements (space-separated): ");
            String[] input = sc.nextLine().trim().split("\\s+");
            int[] nums = Arrays.stream(input)
                    .mapToInt(Integer::parseInt)
                    .toArray();

            System.out.print("Enter target sum: ");
            int target = sc.nextInt();

            List<List<Integer>> triplets = findTriplets(nums, target);

            if (triplets.isEmpty()) {
                System.out.println("No triplets found.");
            } else {
                System.out.println("Triplets summing to " + target + ":");
                triplets.forEach(System.out::println);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}