package com.pluralsight;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Number input
        System.out.println("Enter Number Here: ");
        int num1 = input.nextInt();

        System.out.println("Enter second number here:");
        int num2 = input.nextInt();

        // Mathematical Options
        System.out.println("(A)dd");
        System.out.println("(S)ubtract");
        System.out.println("(M)ultiply");
        System.out.println("(D)ivide");

        System.out.print("Please select a Mathematical Operator: ");
        String option = input.next();

        //Multiply Only
        double result = num1 * num2;

        // Result

        System.out.println("\n" + num1 + "*" + num2 + "=" + result);


    }
}
