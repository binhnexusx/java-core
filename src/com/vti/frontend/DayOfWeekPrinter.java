package com.vti.frontend;

import java.util.Scanner;

public class DayOfWeekPrinter {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Nhập một số từ 1 đến 7: ");
		int day = scanner.nextInt();

		switch (day) {
		case 1:
			System.out.println("Chủ nhật");
			break;
		case 2:
			System.out.println("Thứ 2");
			break;
		case 3:
			System.out.println("Thứ 3");
			break;
		case 4:
			System.out.println("Thứ 4");
			break;
		case 5:
			System.out.println("Thứ 5");
			break;
		case 6:
			System.out.println("Thứ 6");
			break;
		case 7:
			System.out.println("Thứ 7");
			break;
		default:
			System.out.println("Vui lòng nhập số hợp lệ từ 1 đến 7");
			break;
		}

		scanner.close();
	}
}
