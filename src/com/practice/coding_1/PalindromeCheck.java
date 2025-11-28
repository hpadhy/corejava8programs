package com.practice.coding_1;

import java.util.stream.IntStream;

public class PalindromeCheck {public static void main(String[] args) {
    String input1 = "racecar";
    String input2 = "hello";

    System.out.println("\"" + input1 + "\" is palindrome? " + isPalindrome(input1));
    System.out.println("\"" + input2 + "\" is palindrome? " + isPalindrome(input2));
}

    private static boolean isPalindrome(String input) {
        return IntStream.range(0, input.length() / 2)
                .noneMatch(i -> input.charAt(i) != input.charAt(input.length() - i - 1));
    }
}