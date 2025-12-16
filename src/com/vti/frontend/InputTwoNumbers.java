package com.vti.frontend;

import java.util.Scanner;

public class InputTwoNumbers {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter the first number: ");
		double number1 = scanner.nextDouble();

		System.out.print("Enter the second number: ");
		double number2 = scanner.nextDouble();

		if (number1 > number2) {
			System.out.println("The larger number is: " + number1);
		} else {
			System.out.println("The larger number is: " + number2);
		}

		scanner.close();
	}
}
