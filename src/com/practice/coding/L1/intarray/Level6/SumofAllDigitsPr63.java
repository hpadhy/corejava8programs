package com.practice.coding.L1.intarray.Level6;

import java.util.Scanner;

public class SumofAllDigitsPr63 {
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
System.out.print("Enter a number: ");
    int number = scanner.nextInt();
    int sum = 0;

while (number != 0) {
        sum += number % 10; // Extract the last digit
        number /= 10; // Remove the last digit
    }

System.out.println("Sum of digits: " + sum);
}
}
