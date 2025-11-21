package com.demo.test;

import com.demo.queue.LinkedListQueue;

public class TestLinkedListQueue {

	public static void main(String[] args) {
		LinkedListQueue lq = new LinkedListQueue();
		lq.displayData();
		lq.enQueue(100);
		lq.enQueue(500);
		lq.enQueue(200);
		lq.enQueue(400);
		lq.enQueue(600);
		lq.displayData();
		lq.deQueue();
		lq.deQueue();
		lq.deQueue();
		lq.displayData();
		lq.deQueue();
		lq.deQueue();
		lq.deQueue();
		lq.deQueue();
		lq.deQueue();
		lq.displayData();
		lq.enQueue(100);
		lq.enQueue(500);
		lq.enQueue(200);
		lq.enQueue(400);
		lq.enQueue(600);
		lq.displayData();
	}

}
