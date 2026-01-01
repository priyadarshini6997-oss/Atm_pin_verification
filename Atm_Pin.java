package com.index;

import java.util.Scanner;

public class Atm_Pin {

	public static void main(String[] args) {
		System.out.println("Enter your pin number: ");
		int value=1234;
		Scanner sc=new Scanner(System.in);
		int password = sc.nextInt();
		while(password!=value) {
			System.out.println("Incorrect Pin number");
			System.out.println("Enter your pin number");
			password = sc.nextInt();
		}
		System.out.println("Correct pin number");
		sc.close();
	}
}
