package com.demo.stack;

public class StackusingLinkedList {
	Node head;
	class Node{
		int data;
		Node next;
		
		public Node(int data) {
			this.data = data;
		}
		
	}
	public StackusingLinkedList() {
		head = null;
	}
	
	public boolean isEmpty() {
		if (head==null) {
			return true;
		}
		return false;
	}
	
	public void push(int data) {
		Node newnode = new Node(data);
		if (head==null) {
			head = newnode;
		}
		else {
			Node temp = head;
			while(temp.next!=null) {
				temp = temp.next;
			}
			
			temp.next = newnode;
			newnode.next = null;
		}
	}
	
	
	public void pop() {
		if (!isEmpty()) {
			Node temp = head;
			head = temp.next;
			temp.next = null;
		}else {
			System.out.println("List is Empty...");
		}
	}
	
	public void displayData() {
		if (head==null) {
			System.out.println("List is Empty...");
		}else {
			Node temp = head;
			System.out.print(temp.data+"--->");
			while (temp.next!=null) {
				temp = temp.next;
				System.out.print(temp.data+"--->");
			}
			System.out.print("null");
		}
	}
	
}
