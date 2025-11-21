package com.demo.dao;

import java.util.List;

import com.demo.beans.Student;

public interface StudentDAO {

	boolean addStudent(Student s);

	List<Student> displayAll();

	Student findStudById(int id);

	Student findStudByName(String name);

	List<Student> sortById();

	List<Student> sortByName();


}
