package com.demo.linkedList;

public class DoublyLinkedList {
	Node head;

	class Node {
		int data;
		Node next;
		Node prev;

		public Node(int data) {
			this.data = data;
		}
	}

	public DoublyLinkedList() {
		head = null;
	}

	public void addNode(int data) {
		Node newnode = new Node(data);
		if (head == null) {
			head = newnode;
			newnode.prev = head;
			newnode.next = null;
		} else {
			Node temp = head;
			while (temp.next != null) {
				temp = temp.next;
			}
			temp.next = newnode;
			newnode.prev = temp;
			newnode.next = null;
		}
	}

	public void addByValue(int val, int data) {
		Node newnode = new Node(data);
		Node temp = head;
		if (head.data == val) {
			newnode.next = temp.next;
			temp.next = newnode;
			newnode.next.prev = newnode;
			newnode.prev = temp;
		} else {
			while (temp.next != null && temp.data != val) {
				temp = temp.next;
			}
			if (temp.data == val) {
				if (temp.next != null) {
					newnode.next = temp.next;
					temp.next = newnode;
					newnode.next.prev = newnode;
					newnode.prev = temp;
				} else {
					temp.next = newnode;
					newnode.prev = temp;
					newnode.next = null;
				}
			} else {
				System.out.println("Value not found...");
			}
		}
	}

	public void addByPosition(int pos, int data) {
		Node newnode = new Node(data);
		if (pos == 1) {
			newnode.next = head;
			head = newnode;
			newnode.prev = null;
			newnode.next.prev = newnode;
		} else {
			Node temp = head;
			for (int i = 1; i <= pos - 2; i++) {
				temp = temp.next;

			}
			if (temp != null) {
				if (temp.next == null) {
					newnode.next = temp.next;
					temp.next = newnode;
					newnode.prev = temp;
				} else {

					newnode.next = temp.next;
					temp.next = newnode;
					newnode.next.prev = newnode;
					newnode.prev = temp;
				}
			} else {
				System.out.println("Position is beyond the limit...");
			}
		}
	}

	public void deleteByValue(int val) {
		Node temp = head;
		if (temp.data == val) {
			head = temp.next;
			temp.next = null;
		} else {
			while (temp.next != null && temp.data != val) {
				temp = temp.next;
			}
			if (temp.data == val) {
				temp.prev.next = temp.next;
				temp.next = temp.prev;
				temp.next = null;
				temp.prev = null;
			} else {
				System.out.println("Value not found");
			}
		}
	}

	public void deleteByPosition(int pos) {
		Node prevTemp = null;
		Node temp = head;
		if (pos == 1) {
			head = temp.next;
			temp.next.prev = head;
		} else {
			for (int i = 1; i <= pos - 1; i++) {
				prevTemp = temp;
				temp = temp.next;
			}
			if (temp!=null) {
				if (temp.next == null) {
					prevTemp.next = null;
					temp.prev = null;
				}else {
					prevTemp.next = temp.next;
					temp.next.prev = temp.prev;
					temp.next = null;
					temp.prev = null;
				}
			}else {
				System.out.println("Position is beyond the limit...");
			}
		}
	}

	public void displayData() {
		if (head == null) {
			System.out.println("Lsit is empty...");
		} else {
			Node temp = head;
			System.out.print(temp.data + "--->");
			while (temp.next != null) {
				temp = temp.next;
				System.out.print(temp.data + "--->");
			}
			System.out.println("null");
		}
	}
	
	public void displayReverse() {
		if (head == null) {
			System.out.println("Lsit is empty...");
		} else {
			Node temp = head;
			while (temp.next != null) {
				temp = temp.next;
			}
			System.out.print("null--->"+temp.data);
			while (temp.prev != null) {
				temp = temp.prev;
				System.out.print("--->"+temp.data);
			}
		}
	}
}
