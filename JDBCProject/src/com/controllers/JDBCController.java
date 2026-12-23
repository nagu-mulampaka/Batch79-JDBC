package com.controllers;

import java.util.Scanner;

import com.jdbc.JDBCCrudOperationsDemo;
import com.model.StudentDTO;

public class JDBCController {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		JDBCCrudOperationsDemo jdbc = new JDBCCrudOperationsDemo();
		StudentDTO student = new StudentDTO();
		int choice = 0;

		do {
			System.out.println("------- JDBC CRUD Operations Application -------");
			System.out.println("1. Insert Student");
			System.out.println("2. Display All Students");
			System.out.println("3. Search Student By Id");
			System.out.println("4. Update Student");
			System.out.println("5. Delete Student");
			System.out.println("6. Exit");

			System.out.print("\nEnter Your Choice Here: ");
			choice = scanner.nextInt();

			switch (choice) {
			case 1 -> {
				System.out.print("\nEnter Student Id: ");
				int id = scanner.nextInt();
				scanner.nextLine();

				System.out.print("Enter Student Name: ");
				String name = scanner.nextLine();

				System.out.print("Enter Student Course Here: ");
				String course = scanner.nextLine();

				System.out.print("Enter Student Address Here: ");
				String address = scanner.nextLine();
				
				student.setId(id);
				student.setName(name);
				student.setCourse(course);
				student.setAddress(address);

				jdbc.insert(student);
				System.out.println();
			}
			case 2 -> {
				System.out.println();
				jdbc.selectAll();
				System.out.println();
			}
			case 3 -> {
				System.out.print("\nEnter Student Id Here: ");
				int id = scanner.nextInt();
				jdbc.selectStudentById(id);
				System.out.println();
			}
			case 4 -> {
				System.out.print("\nEnter Student Id Here: ");
				int id = scanner.nextInt();
				scanner.nextLine();

				System.out.print("Enter Updated Student Name: ");
				String name = scanner.nextLine();

				System.out.print("Enter Updated Student Course: ");
				String course = scanner.nextLine();

				System.out.print("Enter Updated Student Address: ");
				String address = scanner.nextLine();
				
				student.setId(id);
				student.setName(name);
				student.setCourse(course);
				student.setAddress(address);

				jdbc.updateStudent(student);
				System.out.println();
			}
			case 5 -> {
				System.out.print("\nEnter Student Id Here: ");
				int id = scanner.nextInt();
				jdbc.deleteStudent(id);
				System.out.println();
			}
			case 6 -> System.out.println("Thank You for using our application");
			default -> {
				System.out.println("Invalid Choice! Please Try Again.");
				System.out.println();
				}
			}

		} while (choice != 6);
		scanner.close();

		// jdbc.insert(6, "Kumar", "Java Full Stack", "Hyderabad");
		// jdbc.selectAll();
		// jdbc.selectStudentById(10);
		// jdbc.updateStudent(7, "Rahul", "Python Full Stack", "Vizag");
		// jdbc.deleteStudent(7);
	}

}
