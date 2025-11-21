package com.demo.queue;

import java.util.Iterator;

public class QueueUsingArray {
	int arr[];
	int front;
	int rear;

	public QueueUsingArray() {
		arr = new int[10];
		front = -1;
		rear = -1;
	}
	
	public QueueUsingArray(int size) {
		arr = new int[size];
		front = -1;
		rear = -1;
	}
	
	public boolean isEmpty() {
		if (front==-1) {
			return true;
		}
		return false;
	}
	
	public boolean isFull() {
		if (rear == arr.length-1) {
			return true;
		}
		return false;
	}
	
	public void enQueue(int val) {
		if (!isFull()) {
			if (front == -1) {
				front = 0;
				rear = 0;
				arr[rear] = val;
			}else {
				rear++;
				arr[rear] = val;
			}
		}else {
			System.out.println("Queue is Full...");
		}
	}
	
	public void deQueue() {
		if (!isEmpty()) {
			front++;
		}else {
			System.out.println("Queue is Empty...");
		}
	}
	
	
	public void displayData() {
		if (front==-1) {
			System.out.println("Queue is Empty...");
		}else {
			for (int i = front; i <= rear; i++) {
				System.out.println(arr[i]);
			}
		}
	}
	
}
