package com.demo.service;

import java.util.List;

import com.demo.beans.Student;

public interface StudentService {

	boolean addStudent();

	List<Student> displayAll();

	Student findById();

	Student findByName();

	List<Student> sortById();

	List<Student> sortByName();


}
