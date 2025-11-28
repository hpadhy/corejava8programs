package com.practice.coding.L1;

import java.util.stream.IntStream;

public class Print10x10griddashes_Pr8
{
    public static void main(String[] args) {
        final int rows = 10;
        final int cols = 10;

        // Validate dimensions
        if (rows <= 0 || cols <= 0) {
            System.out.println("Grid dimensions must be positive integers.");
            return;
        }

        // Print the grid using Java 8 streams
        IntStream.range(0, rows).forEach(r -> {
            String row = IntStream.range(0, cols)
                    .mapToObj(c -> "-")
                    .reduce((a, b) -> a + " " + b)
                    .orElse("");
            System.out.println(row);
        });
    }
}
