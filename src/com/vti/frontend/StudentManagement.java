package com.vti.frontend;

import com.vti.entity.Student;

public class StudentManagement {
	public static void main(String[] args) {

		Student s1 = new Student();
		s1.id = 1;
		s1.name = "Bình";
		s1.age = 20;

		Student s2 = new Student();
		s2.id = 2;
		s2.name = "Bánh";
		s2.age = 21;

		Student s3 = new Student();
		s3.id = 3;
		s3.name = "Bèo";
		s3.age = 19;

		s1.toString();
		s2.toString();
		s3.toString();
	}
}
