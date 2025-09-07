package com.codegnan.LoopingStatements;

import java.util.Scanner;

public class PalindromeNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number:");
		int number = sc.nextInt();
		int original_num = number;
		int reverse_num = 0;
		
		while(number!=0) {
			int reminder = number%10;
			reverse_num = reverse_num*10 + reminder;
			number = number/10;
		}
		System.out.println("Reverse Number :"+reverse_num);
		
		if(reverse_num==original_num) {
			System.out.println(original_num+" is a Palindrome Number");
		}else {
			System.out.println(original_num+" is not a Palindrome Number");
		}
		sc.close();
	}

}
