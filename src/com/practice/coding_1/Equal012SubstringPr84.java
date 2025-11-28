package com.practice.coding_1;

import java.util.Scanner;

public class Equal012SubstringPr84 {
    private static boolean hasEqual012(String s) {
        int count0 = 0, count1 = 0, count2 = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '0') count0++;
            else if (ch == '1') count1++;
            else if (ch == '2') count2++;
            else return false; // invalid character
        }
        return count0 == count1 && count1 == count2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string containing only 0, 1, and 2: ");
        String input = sc.nextLine().trim();

        // Validate input
        if (!input.matches("[012]+")) {
            System.out.println("Error: String must contain only digits 0, 1, and 2.");
            return;
        }

        String result = null;
        int n = input.length();

        // Brute-force search for the first substring with equal 0,1,2
        for (int start = 0; start < n; start++) {
            for (int end = start + 1; end <= n; end++) {
                String sub = input.substring(start, end);
                if (hasEqual012(sub)) {
                    result = sub;
                    break; // Found first match
                }
            }
            if (result != null) break;
        }

        if (result != null) {
            System.out.println("First substring with equal 0, 1, and 2: " + result);
        } else {
            System.out.println("No substring found with equal 0, 1, and 2.");
        }
    }

}
