package com.demo.test;

import com.demo.linkedList.SinglyCircularLinkedList;

public class TestSinglyCircularLL {

	public static void main(String[] args) {
		SinglyCircularLinkedList scll = new SinglyCircularLinkedList();
		scll.displayData();
		scll.addData(10);
		scll.addData(30);
		scll.addData(70);
		scll.addData(20);
		scll.displayData();
		scll.addByValue(10, 1010);
		scll.addByValue(70, 7070);
		scll.addByValue(20, 2020);
		scll.displayData();
		scll.addByPosition(9, 1010101);
		scll.displayData();
		scll.deleteByPosition(1);		
		scll.displayData();




	}

}
