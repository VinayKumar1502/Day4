package com.codegnan.javafundamentals;

import java.util.Scanner;

public class CountDigits {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter A number");
		int number=sc.nextInt();
		int count = 0;
		while (number !=0) {
			number/=10;
			count++;
		}
		System.out.println("The count of digits from given number:"+count);
	}

}
