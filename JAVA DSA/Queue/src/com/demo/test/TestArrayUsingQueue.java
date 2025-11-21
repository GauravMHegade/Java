package com.demo.test;

import com.demo.circularQueue.CircularQueueUsingArray;
import com.demo.queue.QueueUsingArray;

public class TestArrayUsingQueue {

	public static void main(String[] args) {
		QueueUsingArray q = new QueueUsingArray(5);
		q.displayData();
		q.enQueue(10);
		q.enQueue(20);
		q.enQueue(30);
		q.enQueue(40);
		q.enQueue(50);
		q.enQueue(60);
		q.displayData();
		q.deQueue();
		q.deQueue();
		q.deQueue();
		System.out.println("======");
		q.displayData();
		q.deQueue();
		q.deQueue();
		q.deQueue();
		System.out.println("======");
		q.displayData();
	}

}
