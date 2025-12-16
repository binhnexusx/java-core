package com.vti.entity;

import java.time.LocalDate;
import java.util.Arrays;

public class Account {
	public int id;
	public String email;
	public String userName;
	public String fullName;
	public Department department;
	public Position position;
	public LocalDate CreateDate;

	public Group[] groups; // mảng các group

	@Override
	public String toString() {
		return "Account [id=" + id + ", email=" + email + ", userName=" + userName + ", fullName=" + fullName
				+ ", department=" + department + ", position=" + position + ", CreateDate=" + CreateDate + ", groups="
				+ Arrays.toString(groups) + "]";
	}
}
