package com.practice.coding.L1.intarray.level1.java;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDup_Pr2 {
    public static void main(String[] args) {
        Integer[] arr = {1, 2, 2, 3, 4, 4, 5};

        List<Integer> uniqueList = Arrays.stream(arr)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Unique Elements: " + uniqueList);

    }
}
