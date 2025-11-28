package com.practice.coding_2;

public class IntegerToBinaryPr86 {public static String convertToBinary(int num) {
    if (num == 0) return "0";
    StringBuilder sb = new StringBuilder();
    while (num > 0) {
        sb.append(num % 2);
        num /= 2;
    }
    return sb.reverse().toString();
}

    public static void main(String[] args) {
        System.out.println(convertToBinary(45)); // 101101

        int num = 45;
        String binary = Integer.toBinaryString(num);
        System.out.println("Binary of " + num + " is: " + binary);
    }
}
