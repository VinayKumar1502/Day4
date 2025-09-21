package com.codegnan.javafundamentals;

import java.util.Scanner;
import java.lang.Math;

public class CompoundInterest {

	public static void main(String[] args) {
		Scanner scanner= new Scanner(System.in);
		System.out.println("Enter Principle");
		double Principle=scanner.nextDouble();
		System.out.println("Enter Time");
		int time = scanner.nextInt();
		System.out.println("Enter rate");
		double rate=scanner.nextDouble();
		double CompoundInterest=Principle*Math.pow((1+rate) ,time) - Principle;
		double totalAmount=Principle*Math.pow((1+rate),time);
		System.out.println("Compound interest:"+CompoundInterest);
		System.out.println("Total Amount:"+totalAmount);
		scanner.close();

	}

}
