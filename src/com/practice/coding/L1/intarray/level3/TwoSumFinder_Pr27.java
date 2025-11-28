package com.practice.coding.L1.intarray.level3;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.IntStream;

public class TwoSumFinder_Pr27 {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15, 4, 5};
        int target = 9;

        Set<Integer> seen = new HashSet<>();
        Optional<int[]> pair = IntStream.of(arr)
                .mapToObj(num -> {
                    int complement = target - num;
                    if (seen.contains(complement)) {
                        return new int[]{complement, num};
                    }
                    seen.add(num);
                    return null;
                })
                .filter(Objects::nonNull)
                .findFirst();
pair.ifPresent(p -> System.out.printf("Pair found: (%d, %d)%n", p[0], p[1]));
      // pair.ifPresentOrElse(
              //  p -> System.out.printf("Pair found: (%d, %d)%n", p[0], p[1]);
              // () -> System.out.println("No pair found.")

    }
    }

