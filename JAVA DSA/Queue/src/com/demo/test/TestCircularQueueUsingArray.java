package com.demo.test;

import com.demo.circularQueue.CircularQueueUsingArray;

public class TestCircularQueueUsingArray {

	public static void main(String[] args) {
		CircularQueueUsingArray cq = new CircularQueueUsingArray(5);
		cq.deQueue();
		cq.enqueue(10);
		cq.enqueue(20);
		cq.enqueue(40);
		cq.enqueue(30);
		cq.enqueue(50);
		cq.enqueue(90);
		cq.enqueue(100);
		System.out.println("========");
		cq.displayData();
		cq.deQueue();
		cq.deQueue();
		cq.deQueue();
		cq.enqueue(200);
		cq.enqueue(300);
		System.out.println("========");
		cq.displayData();

	}

}
