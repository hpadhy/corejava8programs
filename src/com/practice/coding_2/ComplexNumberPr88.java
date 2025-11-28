package com.practice.coding_2;

import java.util.Scanner;

class ComplexNumber {
    private double real;
    private double imaginary;

    // Constructor
    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    // Method to add two complex numbers
    public ComplexNumber add(ComplexNumber other) {
        if (other == null) {
            throw new IllegalArgumentException("Complex number cannot be null");
        }
        return new ComplexNumber(this.real + other.real, this.imaginary + other.imaginary);
    }

    // Override toString for easy display
    @Override
    public String toString() {
        if (imaginary >= 0) {
            return real + " + " + imaginary + "i";
        } else {
            return real + " - " + (-imaginary) + "i";
        }
    }
}

public class ComplexNumberPr88 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input first complex number
            System.out.print("Enter real part of first complex number: ");
            double r1 = sc.nextDouble();
            System.out.print("Enter imaginary part of first complex number: ");
            double i1 = sc.nextDouble();

            // Input second complex number
            System.out.print("Enter real part of second complex number: ");
            double r2 = sc.nextDouble();
            System.out.print("Enter imaginary part of second complex number: ");
            double i2 = sc.nextDouble();

            // Create complex number objects
            ComplexNumber c1 = new ComplexNumber(r1, i1);
            ComplexNumber c2 = new ComplexNumber(r2, i2);

            // Add and display result
            ComplexNumber sum = c1.add(c2);
            System.out.println("Sum of the two complex numbers: " + sum);

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter numeric values.");
        } finally {
            sc.close();
        }

    }
}
