package com.demo.service;

import java.util.List;
import java.util.Scanner;

import com.demo.beans.Student;
import com.demo.dao.StudentDAO;
import com.demo.dao.StudentDAOImpl;

public class StudentServiceImpl implements StudentService {
	StudentDAO sdao;
	
	

	public StudentServiceImpl() {
		sdao = new StudentDAOImpl();
	}



	@Override
	public boolean addStudent() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Id");
		int id = sc.nextInt();
		System.out.println("Enter Student Name");
		String name = sc.next();
		System.out.println("Enter Student Marks");
		int marks = sc.nextInt();
		Student s = new Student(id, name, marks);
		return sdao.addStudent(s);
	}



	@Override
	public List<Student> displayAll() {
		return sdao.displayAll();
	}



	@Override
	public Student findById() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Id: ");
		int id = sc.nextInt();
		return sdao.findStudById(id);
	}



	@Override
	public Student findByName() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Name: ");
		String name = sc.next();
		return sdao.findStudByName(name);
	}



	@Override
	public List<Student> sortById() {
		return sdao.sortById();
	}



	@Override
	public List<Student> sortByName() {
		// TODO Auto-generated method stub
		return sdao.sortByName();
	}

	
	

}
