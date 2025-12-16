package com.vti.backend;

public class Math {

	// Cộng
	public static int add(int a, int b) {
		return a + b;
	}

	// Trừ
	public static int subtract(int a, int b) {
		return a - b;
	}

	// Nhân
	public static int multiply(int a, int b) {
		return a * b;
	}

	// Chia
	public static double divide(int a, int b) {
		if (b == 0) {
			System.out.println("Không thể chia cho 0!");
			return 0;
		}
		return (double) a / b;
	}

	// Tính bình phương
	public static int square(int a) {
		return a * a;
	}

	// Căn bậc hai
	public static double sqrt(double a) {
		return java.lang.Math.sqrt(a); // dùng Math có sẵn của Java
	}
}
