package com.demo.beans;

public class Student implements Comparable<Student> {
	int sId;
	String sName;
	int marks;
	
	public Student() {
		super();
	}

	public Student(int sId, String sName, int marks) {
		super();
		this.sId = sId;
		this.sName = sName;
		this.marks = marks;
	}

	public int getsId() {
		return sId;
	}

	public void setsId(int sId) {
		this.sId = sId;
	}

	public String getsName() {
		return sName;
	}

	public void setsName(String sName) {
		this.sName = sName;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student [sId=" + sId + ", sName=" + sName + ", marks=" + marks + "]";
	}

	@Override
	public int compareTo(Student s) {
		return Integer.compare(this.getsId(), s.getsId());
	}
	

}
