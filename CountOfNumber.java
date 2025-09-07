package com.codegnan.LoopingStatements;

import java.util.Scanner;

public class CountOfNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int number = sc.nextInt();
		int count=0;
		if(number ==0) {
			count =1;
		}else {
			while(number!=0) {                //ex..2222!=0
				number = number/10;     //2222/10 = 222
					count++;                  //1
			}
		}
		System.out.println(count);
	}
}
