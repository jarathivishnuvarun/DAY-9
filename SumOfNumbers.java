package com.codegnan.LoopingStatements;

import java.util.Scanner;

public class SumOfNumbers {
	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter the number:");
		int n  = sc.nextInt();//n=1234
		int sum = 0;
		while(n!=0) {             //1234!=0(true)
			int reminder = n%10;  //(1234/10)=4 reminder =4;
			sum+=reminder;        //sum=sum+reminder;sum=0+4;
			n/=10;                 //n=n/10=1234/10=123=n
		}
		System.out.println("The sum of n is:"+sum);
		sc.close();
	}

}
