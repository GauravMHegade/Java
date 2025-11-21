package com.demo.test;

import com.demo.queue.ArrayQueue;

public class TestArrayQueue {

	public static void main(String[] args) {
		ArrayQueue q = new ArrayQueue(4);
		q.displayData();
		q.enQueue(100);
		q.enQueue(300);
		q.enQueue(400);
		q.enQueue(200);
		q.displayData();
		System.out.println("====");
		q.deQueue();
		q.deQueue();
		q.displayData();

	}

}
