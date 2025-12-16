package com.vti.frontend;

import java.util.Scanner;

public class Loop {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số vô đây: ");
		int number = scanner.nextInt();
		for (int i = 1; i <= number; i++) {
			System.out.println("Số " + i);
		}
	}
}
