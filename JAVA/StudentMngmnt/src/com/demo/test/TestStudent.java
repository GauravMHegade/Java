package com.demo.test;

import com.demo.service.StudentServiceImpl;

import java.util.List;
import java.util.Scanner;

import com.demo.beans.Student;
import com.demo.service.StudentService;

public class TestStudent {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StudentService sservice = new StudentServiceImpl();
		
		int choice = 0;
		
		do {
			System.out.println("1.Add Student");
			System.out.println("2.Display All Students");
			System.out.println("3.Find Student By Id");
			System.out.println("4.Find Student By Name");
			System.out.println("5.Sort by Id");
			System.out.println("6.Sort by Name");
			System.out.println("Enter Choice");
			choice = sc.nextInt();
			
			switch (choice) {
			case 1->{
				boolean status = sservice.addStudent();
				if (status) {
					System.out.println("Successfully Added");
				} else {
					System.out.println("Not added");
				}
			}
			case 2->{
				List<Student> slist = sservice.displayAll();
				for (Student student : slist) {
					System.out.println(student);
				}
			}
			case 3->{
				Student s = sservice.findById();
				if (s!=null) {
					System.out.println(s);
				} else {
					System.out.println("Not Found");
				}
			}
			
			case 4->{
				Student s = sservice.findByName();
				if (s!=null) {
					System.out.println(s);
				} else {
					System.out.println("Not Found");
				}
			}
			
			case 5->{
				List<Student> slist = sservice.sortById();
				for (Student student : slist) {
					System.out.println(student);
				}
			}
			
			case 6->{
				List<Student> slist = sservice.sortByName();
				for (Student student : slist) {
					System.out.println(student);
				}
			}

			
			default->
				System.out.println("Invalid Choice");
			}
		} while (choice!=6);
		

	}

}
