package com.demo.stack;

public class StackLinkedList {
	Node top;

	class Node {
		int data;
		Node next;

		public Node(int data) {
			this.data = data;
			next = null;
		}
	}

	public StackLinkedList() {
		top = null;
	}

	public void push(int data) {
		Node newnode = new Node(data);
		if (!isEmpty()) {
			newnode.next = top;
			top = newnode;
			System.out.println("Element Pushed");

		} else {
			top = newnode;
//			newnode.next = null;
			System.out.println("Element Pushed");
		}
	}
	
	public void pop() {
		if (!isEmpty()) {
			Node temp = top;
			top = top.next;
			temp.next = null;
			System.out.println("Element Popped...");
		}else {
			System.out.println("Stack is empty");
		}
	}

	public boolean isEmpty() {
		if (top == null){
			return true;
		}
		return false;
	}

	
	public void displayData() {
		if (top == null) {
			System.out.println("Stack is empty...");
		}else {
			Node temp = top;
			System.out.print(temp.data);
			while (temp.next!=null) {
				temp = temp.next;
				System.out.print(", "+temp.data);
			}System.out.println();
		}
	}
	
	
}
