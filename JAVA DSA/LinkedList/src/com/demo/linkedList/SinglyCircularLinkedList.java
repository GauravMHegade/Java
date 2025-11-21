package com.demo.linkedList;

import java.util.Iterator;

public class SinglyCircularLinkedList {
	Node head;
	class Node{
		int data;
		Node next;
		public Node(int data) {
			this.data = data;
		}	
	}
	public SinglyCircularLinkedList() {
		head = null;
	}
	
	public void addData(int data) {
		Node newnode = new Node(data);
		if (head == null) {
			head = newnode;
			newnode.next = head;
		}else {
			Node temp = head;
			while (temp.next!=head) {
				temp = temp.next;
			}
			temp.next = newnode;
			newnode.next = head;
		}
	}
	
	public void addByValue(int val, int data) {
		Node newnode = new Node(data);
		Node temp = head;
//		if (temp.data == val) {
//			newnode.next = temp.next;
//			temp.next = newnode;
//		}else {
			while (temp.next!=head && temp.data!=val) {
				temp = temp.next;
			}
			if (temp.data==val) {
				if (temp.next == head) {
					temp.next = newnode;
					newnode.next = head;
				}else {
					newnode.next = temp.next;
					temp.next = newnode;
				}
			}else {
				System.out.println("Value not found");
			}
//		}
	}
	
	
	public void addByPosition(int pos, int data) {
		Node newnode = new Node(data);
		Node temp = head;		
		
		if (pos==1) {
			newnode.next = temp;
			while (temp.next!=head) {
				temp = temp.next;
			}
			temp.next = newnode;
			head = newnode;
		}else {
			for (int i = 1; i <= pos-2; i++) {
				temp = temp.next;
			}
			if (temp!=head) {
				newnode.next = temp.next;
				temp.next = newnode;
			}else {
				System.out.println("Position is beyond the limit");
			}
		}
	}
	
	
	public void deleteByPosition(int pos) {
		Node temp = head;
		Node prevTemp = null;
		if (pos==1) {
			head = temp.next;
			temp.next = null;
			while (temp.next!=head) {
				temp = temp.next;
			}
			temp.next = head;
		}else{
			for (int i = 1; i <= pos-1; i++) {
				prevTemp = temp;
				temp = temp.next;
			}
			if (temp.next!=head) {
				prevTemp.next = head;
				temp.next = head;
			}else {
			System.out.println("Position is beyond the limit");
			}
		}
	}

	public void displayData() {
		if (head==null) {
			System.out.println("List is Empty...");
		}else {
			Node temp = head;
			System.out.print(temp.data+"--->");
			while (temp.next!=head) {
				temp = temp.next;
				System.out.print(temp.data+"--->");
			}
			System.out.println("head");
		}
		
	}
	
}
