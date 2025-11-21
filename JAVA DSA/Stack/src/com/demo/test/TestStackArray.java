package com.demo.test;

import com.demo.stack.StackArray;

public class TestStackArray {

	public static void main(String[] args) {
		StackArray sarr = new StackArray(5);
		sarr.displayData();
		sarr.push(50);
		sarr.push(10);
		sarr.push(40);
		sarr.push(20);
		sarr.push(60);
		sarr.push(90);
		sarr.push(30);
		sarr.displayData();
		sarr.pop();
		sarr.pop();
		sarr.pop();
		sarr.displayData();
		sarr.push(100);
		sarr.push(200);
		sarr.push(400);
		sarr.push(600);
		sarr.displayData();

	}

}
