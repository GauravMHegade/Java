package com.demo.test;

class A{
	private int a1;
	
	public A() {
		System.out.println("in default of A");
	}
	
	public A(int a) {
		this.a1 = a;
		System.out.println("in parameterized of A");
	}
	
}

class B extends A{
	private int b1;
	
	public B() {
		super(2);
		System.out.println("in default of B");
	}
	
	public B(int b) {
		super();//calls the default constructor of immediate parent class
//		super(b);//calls the parameterized constructor of immediate parent class
		this.b1 = b;
		System.out.println("in parameterized of B");
	}
	
}

public class constructor {

	
	public static void main(String[] args) {
		B b01 = new B(1);
		B b02 = new B();
	}

}




