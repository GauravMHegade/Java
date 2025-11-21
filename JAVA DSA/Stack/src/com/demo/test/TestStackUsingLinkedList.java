package com.demo.test;

import com.demo.stack.StackusingLinkedList;

public class TestStackUsingLinkedList {

	public static void main(String[] args) {
		StackusingLinkedList sll = new StackusingLinkedList();
		sll.pop();
		sll.pop();
		sll.push(10);
		sll.push(50);
		sll.push(12);
		sll.push(45);
		sll.displayData();
		sll.pop();
		sll.push(100);
		sll.push(300);
		sll.displayData();

	}

}
