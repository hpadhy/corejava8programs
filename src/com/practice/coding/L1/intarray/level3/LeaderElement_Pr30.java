package com.practice.coding.L1.intarray.level3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class LeaderElement_Pr30 {
    public static List<Integer> findLeaders(int[] arr) {
        if (arr == null || arr.length == 0) {
            return Collections.emptyList();
        }

        List<Integer> leaders = new ArrayList<>();
        int maxFromRight = arr[arr.length - 1];
        leaders.add(maxFromRight); // Last element is always a leader

        // Traverse from right to left
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] >= maxFromRight) {
                maxFromRight = arr[i];
                leaders.add(maxFromRight);
            }
        }

        // Reverse to maintain original order
        Collections.reverse(leaders);
        return leaders;
    }

    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};

        // Find leaders
        List<Integer> leaders = findLeaders(arr);

        // Print using Java 8 streams
        String result = leaders.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        System.out.println("Leaders: " + result);
    }
}