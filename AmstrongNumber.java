package com.codegnan.LoopingStatements;

import java.util.Scanner;

public class AmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int original = number;
        int result = 0;

        int digits = 0;
        int temp = number;
        while (temp != 0) {
            digits++;
            temp /= 10;
        }

        temp = number;
        while (temp != 0) {
            int digit = temp % 10;

            int power = 1;
            for (int i = 1; i <= digits; i++) {
                power = power * digit;
            }

            result += power;
            temp /= 10;
        }

        if (result == original) {
            System.out.println(original + " is an Armstrong number.");
        } else {
            System.out.println(original + " is NOT an Armstrong number.");
        }

        sc.close();
    }
}