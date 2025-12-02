package com.practice.coding_2;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class ReplaceOwithRepeation {
    public static void main(String[] args) {
        String input = "tomorrow";
        // Counter to track how many 'o's have been replaced
        AtomicInteger counter = new AtomicInteger(1);

        // Process each character using Java 8 streams
        String result = input.chars()
                .mapToObj(c -> {
                    if (c == 'o' || c == 'O') {
                        // Replace 'o' with increasing number of '$'
                        return new String(new char[counter.getAndIncrement()]).replace("\0", "$");
                    } else {
                        // Keep other characters as they are
                        return String.valueOf((char) c);
                    }
                })
                .collect(Collectors.joining());

        System.out.println("result of tomorrow is "+result);
    }
}
