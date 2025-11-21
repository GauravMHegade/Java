package com.demo.circularQueue;

import java.util.Iterator;

public class CircularQueueUsingArray {
	int arr[];
	int front;
	int rear;
	
	public CircularQueueUsingArray() {
		arr = new int[10];
		front = -1;
		rear = -1;
	}
	
	public CircularQueueUsingArray(int size) {
		arr = new int[size];
		front = -1;
		rear = -1;
	}
	
	public boolean isEmpty() {
		if (front == -1 && rear == -1) {
			return true;
		}
		return false;
	}
	
	public boolean isFull() {
		if (front == (rear+1)%arr.length) {
			return true;
		}
		return false;
	}
	
	public void enqueue(int val) {
		if (!isFull()) {
			if (front==-1) {
				front = 0;
//				rear = 0;
				rear = (rear+1)%arr.length; //repetition of code
				arr[rear] = val;
			}else {
				rear = (rear+1)%arr.length; //repetition of code
				arr[rear] = val;
			}
		}else {
			System.out.println("Queue is full...");
		}
	}
	
	public void deQueue() {
		if (!isEmpty()) {
			if (front == rear) {
				rear = -1;
				front = -1;
			}
			else {
				front = (front+1) % arr.length;			
			}
		}else {
			System.out.println("Queue is empty...");
		}
	}
	
	
	public void displayData() {
		if (isEmpty()) {
	        System.out.println("Queue is empty...");
	        return;
	    }

	    int i = front;
	    while (true) {
	        System.out.println(arr[i]);
	        if (i == rear) {
	            break;
	        }
	        i = (i + 1) % arr.length;
	    }
	}


	
}
