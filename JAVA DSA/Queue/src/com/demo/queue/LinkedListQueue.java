package com.demo.queue;

public class LinkedListQueue {
	Node front;
	Node rear;

	class Node {
		int data;
		Node next;

		public Node(int data) {
			this.data = data;
			next = null;
		}
	}

	public LinkedListQueue() {
		front = null;
		rear = null;
	}

	public void enQueue(int data) {
		Node newnode = new Node(data);
		if (!isEmpty()) {
			rear.next = newnode;
			rear = newnode;
			newnode.next = null;
		}else {
			front = newnode;
			rear = newnode;
			newnode.next = null;
		}
	}

	
	
	public void deQueue() {
		if (!isEmpty()) {
			Node temp = front;
			front = front.next;
			if (front==null) {
				rear = null;
			}
			temp.next = null;
		}else {
			System.out.println("Queue is Empty...");
		}
	}
	
	
	
	
	
	
	public void displayData() {
		if (isEmpty()) {
			System.out.println("Queue is Empty...");
		}else {
			Node temp = front;
			System.out.print(temp.data+"--->");
			while (temp.next!=null) {
				temp = temp.next;
				System.out.print(temp.data+"--->");
			}System.out.println("null");
		}
	}
	
	
	public boolean isEmpty() {
		if (front == null && rear == null) {
			return true;
		}
		return false;
	}

}
