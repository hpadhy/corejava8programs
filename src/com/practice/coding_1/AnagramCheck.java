package com.practice.coding_1;

import java.util.Scanner;

public class AnagramCheck {
    public static boolean areAnagrams(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return false; // Null strings can't be anagrams
        }

        // Remove spaces and convert to lowercase for case-insensitive comparison
        String s1 = str1.replaceAll("\\s+", "").toLowerCase();
        String s2 = str2.replaceAll("\\s+", "").toLowerCase();

        // Quick length check
        if (s1.length() != s2.length()) {
            return false;
        }

        // Sort characters using Java 8 Streams and compare
        String sorted1 = s1.chars()
                .sorted()
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();

        String sorted2 = s2.chars()
                .sorted()
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();

        return sorted1.equals(sorted2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter first string: ");
            String str1 = scanner.nextLine();

            System.out.print("Enter second string: ");
            String str2 = scanner.nextLine();

            if (areAnagrams(str1, str2)) {
                System.out.println("✅ The strings are anagrams.");
            } else {
                System.out.println("❌ The strings are NOT anagrams.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }

    }}
