package com.demo.test;

import com.demo.linkedList.DoublyLinkedList;

public class TestDoublyLinkedList {

	public static void main(String[] args) {
		DoublyLinkedList dll = new DoublyLinkedList();
		dll.addNode(100);
		dll.addNode(1000);
		dll.addNode(30);
		dll.addNode(78);
//		dll.displayData();
//		dll.addByValue(79,7777);
//		dll.displayData();
		dll.addByPosition(1, 11111);
		dll.addByPosition(5, 11111);
//		dll.addByPosition(8, 11111);//position is beyond the limit
		dll.displayData();
		dll.deleteByValue(79);
		dll.displayData();
		dll.deleteByPosition(7);
		dll.displayData();
		dll.displayReverse();

	}

}
