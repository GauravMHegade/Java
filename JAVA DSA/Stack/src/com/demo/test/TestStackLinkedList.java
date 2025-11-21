package com.demo.test;

import com.demo.stack.StackLinkedList;

public class TestStackLinkedList {

	public static void main(String[] args) {
		StackLinkedList sll = new StackLinkedList();
		sll.displayData();
		sll.push(10);
		sll.push(20);
		sll.push(40);
		sll.push(25);
		sll.push(35);
		sll.displayData();
		sll.pop();
		sll.pop();
		sll.displayData();


	}

}
