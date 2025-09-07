package com.codegnan.LoopingStatements;

import java.util.Scanner;

public class ReverseaNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int number = sc.nextInt();
		int orginalnumber = number;
		int revnumber = 0;
		
		while(number!=0) {                         //ex..number =456!=0;
			int reminder = number%10;              //456%10=6
			revnumber = revnumber*10+reminder;     //revnumber = 0*10+6=6;
			number = number/10; //number = 456/10=45;
		}
			if(revnumber<0) {
				revnumber *=-1;
				}
		System.out.println("The reverse of original number is :"+revnumber);
		sc.close();

	}

}
