package com.demo.linkedList;

public class SinglyLinkedList {
	Node head;

	class Node {
		int data;
		Node next;

		public Node(int data) {
			this.data = data;
			next = null;
		}
	}

	public SinglyLinkedList() {
		head = null;
	}

	public void addNode(int data) {
		Node newnode = new Node(data);
		if (head == null) {
			head = newnode;
		} else {
			Node temp = head;
			while (temp.next != null) {
				temp = temp.next;
			}
			temp.next = newnode;
		}
	}

	public void addByValue(int val, int data) {
		Node newnode = new Node(data);
		if (head.data == val) {
			newnode.next = head.next;
			head.next = newnode;
		} else {
			Node temp = head;
			while (temp.next != null && temp.data != val) {
				temp = temp.next;
			}
			if (temp.data == val) {
				newnode.next = temp.next;
				temp.next = newnode;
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
		} else {
			Node temp = head;
			for (int i = 1; i <= pos - 2; i++) {
				temp = temp.next;
			}
			if (temp.next != null) {
				newnode.next = temp.next;
				temp.next = newnode;
			} else {
				System.out.println("Position is out of Bound...");
			}
		}
	}

	public void deleteByPosition(int pos) {
		if (head != null) {
			Node prevTemp = null;
			Node temp = head;
			if (pos == 1) {
				head = temp.next;
				temp.next = null;
			} else {
				for (int i = 1;temp!=null && i <= pos - 1; i++) {
					prevTemp = temp;
					temp = temp.next;
				}
				if (temp != null) {
					prevTemp.next = temp.next;
					temp.next = null;
				} else {
					System.out.println("Limit is Out of Bound...");
				}
			}
		}
	}
	
	public void deleteByValue(int val) {
		if (head.data == val) {
			head= head.next;
		}else {
			Node prevtemp = null;
			Node temp = head;
			while (temp.next!=null && temp.data!=val) {
				prevtemp = temp;
				temp = temp.next;
			}
			if (temp.data==val) {
				prevtemp.next = temp.next;
				temp.next = null;
			}else {
				System.out.println("Value not found..");
			}
		}
	}

	
	public void displayDataReverse() {
		 displayReverse(head);
	}
	
	
	private void displayReverse(Node head) {
		if (head==null) {
			return;
		}else {
			displayReverse(head.next);
			System.out.println(head.data);
		}
		
	}

	public void display() {
		if (head == null) {
			System.out.println("List is Empty...");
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

}
