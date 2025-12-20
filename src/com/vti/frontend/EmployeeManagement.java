package com.vti.frontend;

import java.time.LocalDate;

import com.vti.entity.Account;
import com.vti.entity.Department;
import com.vti.entity.Group;
import com.vti.entity.Position;
import com.vti.entity.PositionName;

public class EmployeeManagement {
	public static void main(String[] args) {

		// Khởi tạo đối tượng Department
		Department department1 = new Department();
		department1.id = 1;
		department1.name = "Engineering Department";

		Department department2 = new Department();
		department2.id = 2;
		department2.name = "Project Management Department";

		// Khởi tạo đối tượng Position
		Position position1 = new Position();
		position1.positionId = 1;
		position1.postioName = PositionName.Dev;

		Position position2 = new Position();
		position2.positionId = 2;
		position2.postioName = PositionName.Test;

		Position position3 = new Position();
		position3.positionId = 3;
		position3.postioName = PositionName.Scrum_Master;

		Position position4 = new Position();
		position4.positionId = 4;
		position4.postioName = PositionName.PM;

		// Tạo ra các đối tượng Account
		Account account1 = new Account();
		account1.id = 1;
		account1.email = "binhhoangdev9@gmail.com";
		account1.userName = "binhyasua";
		account1.fullName = "Hoang Thanh Binh";
		account1.department = department1;
		account1.position = position1;
		account1.CreateDate = LocalDate.now();

		Account account2 = new Account();
		account2.id = 2;
		account2.email = "daonq2@gmail.com";
		account2.userName = "daonq2";
		account2.fullName = "Nguyễn Đạo 2";
		account2.department = department1;
		account2.position = position2;
		account2.CreateDate = LocalDate.now();

		Account account3 = new Account();
		account3.id = 3;
		account3.email = "daonq3@gmail.com";
		account3.userName = "daonq3";
		account3.fullName = "Nguyễn Đạo 3";
		account3.department = department2;
		account3.position = position3;
		account3.CreateDate = LocalDate.of(2020, 9, 23);

		Account account4 = new Account();
		account4.id = 3;
		account4.email = "thiebao24@gmail.com";
		account4.userName = "thienbao";
		account4.fullName = "Hoàng Thiên Bảo";
		account4.department = department2;
		account4.position = position4;
		account4.CreateDate = LocalDate.of(2020, 9, 23);

		// Tạo ra các đối tượng Group
		Group group1 = new Group();
		group1.id = 1;
		group1.name = "football";
		group1.creator = account1;
		group1.createDate = LocalDate.now();

		Group group2 = new Group();
		group2.id = 2;
		group2.name = "Trainee";
		group2.creator = account3;
		group2.createDate = LocalDate.now();

		Group group3 = new Group();
		group3.id = 3;
		group3.name = "Mentor";
		group3.creator = account3;
		group3.createDate = LocalDate.of(2024, 10, 20);

		// Khai báo các group mà mỗi account tham gia.
		Group[] groups_Account1 = { group1, group2 };
		account1.groups = groups_Account1;

		Group[] groups_Account2 = { group1, group2, group3 };
		account2.groups = groups_Account2;

		Group[] groups_Account3 = { group2 };
		account3.groups = groups_Account3;

		System.out.println(account1.toString());

		printAccountDepartment(account2);
		hasAnyGroup(account3);
	}

	// tìm hiểu sao nó đổ vào cái func này như nào.
	public static void printAccountDepartment(Account account) {
		if (account == null) {
			System.out.println(" Không tồn tại account này");
			return;

		}
		if (account.department == null) {
			System.out.println("Account " + account.userName + " không nằm trong phòng ban nào");
		} else {
			System.out.println("Phòng ban của nhân viên " + account.fullName + " là " + account.department);
		}
	}

	public static void hasAnyGroup(Account account) {
		if (account == null) {
			System.out.println("Không tồn tại account này");
			return;
		}

		if (account.groups == null || account.groups.length == 0) {
			System.out.println("Nhân viên này chưa tham gia group nào, trừ lương");
			return;
		}

		int groupCount = account.groups.length;

		if (groupCount == 1 || groupCount == 2) {
			System.out.print("Group của nhân viên này là: ");
			for (int i = 0; i < account.groups.length; i++) {
				System.out.print(account.groups[i].name);
				if (i < groupCount - 1) {
					System.out.print(", ");
				}
			}
			System.out.println();
		} else if (groupCount == 3) {
			System.out.println("Nhân viên này là người quan trọng, tham gia nhiều group");
		} else {
			System.out.println("Nhân viên này là người hóng chuyện, tham gia tất cả các group");
		}
	}
}
