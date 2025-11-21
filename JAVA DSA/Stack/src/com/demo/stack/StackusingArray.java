package com.demo.stack;

public class StackusingArray {
	int arr[];
	private int top;

	public StackusingArray() {
		arr = new int[10];
		top = -1;//stack is empty
	}

	public StackusingArray(int size) {
		arr = new int[size];
		top = -1;
	}
	
	public boolean isEmpty() {
		if(top == -1) {
			return true;
		}
		return false;
	}
	
	public boolean isFull() {
		if(top == arr.length-1) {
			return true;
		}
		return false;
	}
	
	public void push(int val) {
		if (!isFull()) {
			top++;
			arr[top] = val;
			System.out.println(val+ " Pushed");
		}else {
			System.out.println("Stack is Full...");
		}
	}
	
	public void pop() {
		if (!isEmpty()) {
			int num = arr[top];
			top--;
			System.out.println(num+" poped");
		}else {
			System.out.println("Stack is Empty...");
		}
	}
	
	public void displayData() {
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

}
