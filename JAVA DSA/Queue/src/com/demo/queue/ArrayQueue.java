package com.demo.queue;

public class ArrayQueue {
	int arr[];
	int front;
	int rear;

	public ArrayQueue() {
		arr = new int[10];
		front = -1;
		rear = -1;
	}
	
	public ArrayQueue(int size) {
		arr = new int[size];
		front = -1;
		rear = -1;
	}
	
	
	public void enQueue(int data) {
		if (!isFull()) {
			if (front == -1) {
				front = 0;
				rear = 0;
				arr[rear]=data;
			}else {
				rear++;
				arr[rear] = data;
			}
			
		}else {
			System.out.println("Queue is full");
		}
	}
	
	
	public void deQueue() {
		if (!isEmpty()) {
			front++;
		}else {
			System.out.println("Queue is Empty");
		}
	}
	
	
	public void displayData() {
		if (isEmpty()) {
			System.out.println("Queue is Empty...");
		}else {
			for (int i = front; i <= rear; i++) {
				System.out.print(arr[i]+", ");
				
			}
		}
	}
	
	
	public boolean isEmpty() {
		if (front == -1 && rear == -1) {
			return true;
		}
		return false;
	}
	
	public boolean isFull() {
		if (rear == arr.length) {
			return true;
		}
		return false;
	}

}
