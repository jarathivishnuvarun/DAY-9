package com.codegnan.LoopingStatements;

import java.util.Scanner;

public class FibonacciSequence {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value for Fibonacci Sequence:");
		int n =sc.nextInt();
		int first = 0,second = 1;
		for(int i = 0;i<=n;i++) {
			System.out.print(first);
			if(i<n) {
				System.out.print(" ");
			}
			int next = first+second;
			first = second;
			second = next;
		}
		sc.close();

	}

}
