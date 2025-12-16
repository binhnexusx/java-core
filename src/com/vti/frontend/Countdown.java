package com.vti.frontend;

import java.util.Scanner;

public class Countdown {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Nhập số muốn đếm lùi: ");
		int startNumber = scanner.nextInt();

		if (startNumber < 0) {
			System.out.println("Vui lòng nhập số >= 0");
		} else {
			System.out.println("Đếm lùi từ " + startNumber + " xuống 0:");
			for (int i = startNumber; i >= 0; i--) {
				System.out.println(i);
			}
		}

		scanner.close();
	}
}
