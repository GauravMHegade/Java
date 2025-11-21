package com.demo.stack;

import java.util.Iterator;

public class StackArray {
	int arr[];
	int top;

	public StackArray() {
		arr = new int[10];
		top = -1;
	}

	public StackArray(int size) {
		arr = new int[size];
		top = -1;
	}

	public boolean isEmpty() {
		if (top == -1) {
			return true;
		}
		return false;
	}

	public boolean isFull() {
		if (top == arr.length-1) {
			return true;
		}
		return false;
	}
	
	public void push(int data) {
		if (!isFull()) {
			top++;
			arr[top] = data;
			System.out.println(data+" pushed successfully");
		}else {
			System.out.println("Stack is full...");
		}
	}
	
	public void pop() {
		if (!isEmpty()) {
			top--;
			System.out.println("Popped element successfully");
		}else {
			System.out.println("Stack is empty...");
		}
	}
	
	public void displayData() {
		if (!isEmpty()) {
			for (int i = 0; i <= top; i++) {
				System.out.println(arr[i]+", ");
			}
		}else {
			System.out.println("Stack is Empty...");
		}
	}

}
