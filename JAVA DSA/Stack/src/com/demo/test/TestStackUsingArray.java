package com.demo.test;

import com.demo.stack.StackusingArray;

public class TestStackUsingArray {

	public static void main(String[] args) {
		StackusingArray sarr = new StackusingArray(6);
		sarr.pop();
		sarr.push(1);
		sarr.push(2);
		sarr.push(3);
		sarr.push(4);
		sarr.push(5);
		sarr.push(6);
		sarr.push(7);
		sarr.pop();
		sarr.pop();
		sarr.pop();
		sarr.push(6);
		sarr.push(7);
		
	}

}
