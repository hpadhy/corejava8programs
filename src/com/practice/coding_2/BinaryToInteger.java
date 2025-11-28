package com.practice.coding_2;

public class BinaryToInteger {
    public static void main(String[] args) {
        String binaryString = "1010"; // Binary representation
        int decimal = Integer.parseInt(binaryString, 2); // Convert to decimal
        System.out.println("Binary: " + binaryString + ", Decimal: " + decimal);

        //2nd way
        String binaryString = "1101"; // Binary representation
        int decimal = 0;
        int length = binaryString.length();

        for (int i = 0; i < length; i++) {
            if (binaryString.charAt(i) == '1') {
                decimal += Math.pow(2, length - i - 1); // Add power of 2 for each '1'
            }
        }
        System.out.println("Binary: " + binaryString + ", Decimal: " + decimal);
    }
}
