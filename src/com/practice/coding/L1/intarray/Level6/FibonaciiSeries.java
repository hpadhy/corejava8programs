package com.practice.coding.L1.intarray.Level6;

public class FibonaciiSeries {
    public static void main(String[] args) {


    int n = 10; // Number of terms
    int n1 = 0, n2 = 1;

    System.out.print(n1 + " " + n2); // Print first two terms

    for (int i = 2; i < n; i++) {
        int n3 = n1 + n2;
        System.out.print(" " + n3);
        n1 = n2;
        n2 = n3;
    }
}
}
