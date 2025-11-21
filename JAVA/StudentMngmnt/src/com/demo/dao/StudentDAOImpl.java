package com.demo.dao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.demo.beans.Student;

public class StudentDAOImpl implements StudentDAO {
	static ArrayList<Student> slist = new ArrayList<Student>();
	static {
		slist.add(new Student(1, "abc", 80));
		slist.add(new Student(2, "def", 82));
		slist.add(new Student(30, "ghi", 67));
		slist.add(new Student(3, "ghi", 67));
	}

	@Override
	public boolean addStudent(Student s) {
		return slist.add(s);
	}

	@Override
	public List<Student> displayAll() {
		return slist;
	}

	@Override
	public Student findStudById(int id) {
		for (Student student : slist) {
			if (student.getsId()==id) {
				return student;
			}
		}
		return null;
	}

	@Override
	public Student findStudByName(String name) {
		for (Student student : slist) {
			if (student.getsName().equals(name)) { //== operator not works on string so use equal() method
				return student;
			}
		}
		return null;
	}

	@Override
	public List<Student> sortById() {
//		Collections.sort(slist, new Comparator<Student>() {//use this if you use the comparator
//			@Override
//			public int compare(Student s1, Student s2) {
//				// TODO Auto-generated method stub
//				return Integer.compare(s1.getsId(), s2.getsId());
//			}
//		});
		
		
		Collections.sort(slist);//if you use the comparable(in student class) use this only
		return slist;
	}

	@Override
	public List<Student> sortByName() {
		Collections.sort(slist);
		return slist;
	}
	
	}

