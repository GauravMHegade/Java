package com.demo.test;

import com.demo.linkedList.SinglyLinkedList;

public class TestSinglyLinkedList {

	public static void main(String[] args) {
		SinglyLinkedList sll = new SinglyLinkedList();
		sll.display();
		sll.addNode(40);
		sll.addNode(10);
		sll.addNode(50);
		sll.addNode(30);
		sll.addNode(20);
		sll.display();
//		sll.addByValue(40, 400);
//		sll.addByValue(50, 400);
//		sll.addByValue(20, 400);
//		sll.addByValue(200, 400);//value not found
//		sll.display();
//		sll.addByPosition(1, 1111);
//		sll.display();
//		sll.addByPosition(3, 3333);
//		sll.display();
//		sll.addByPosition(8, 8888);//position is out of bound
//		sll.display();
//		sll.deleteByPosition(1);
//		sll.display();
//		sll.deleteByPosition(2);
//		System.out.println("==");
//		sll.display();
//		sll.deleteByPosition(3);
		sll.deleteByValue(60);
		sll.display();
		sll.displayDataReverse();





	}

}
