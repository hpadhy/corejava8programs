package com.practice.coding_1;

import java.util.regex.Pattern;

public class ValidateIPAddress {public static boolean isValidIPv4(String ip) {
    String ipv4Pattern = "^(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\." +
            "(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\." +
            "(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\." +
            "(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$";
    return Pattern.matches(ipv4Pattern, ip);
}

    public static void main(String[] args) {
        System.out.println("192.168.1.1 is valid: " + isValidIPv4("192.168.1.1"));
        System.out.println("256.100.50.25 is valid: " + isValidIPv4("256.100.50.25"));
    }
}
