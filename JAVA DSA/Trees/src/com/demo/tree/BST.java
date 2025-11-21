package com.demo.tree;

public class BST {
	Node root;

	class Node {
		int data;
		Node left;
		Node right;

		public Node(int data) {
			this.data = data;
			left = null;
			right = null;
		}
	}

	public BST() {
		root = null;
	}

	public void insertNode(int val) {
		insertData(root, val);
	}

	private Node insertData(Node root, int val) {
		Node newnode = new Node(val);
		if (root == null) {
			root = newnode;
			return root;
		} else {
			if (val < root.data) {
				root.left = insertData(root.left, val);
			} else {
				root.right = insertData(root.right, val);
			}
		}

		return root;

	}
	
	
	public void inorder() {
		inorderTraversal(root);
	}

	private void inorderTraversal(Node root) {
		if (root != null); {
			inorderTraversal(root.left);
			System.out.println(root.data+", ");
			inorderTraversal(root.right);
		}
		
	}

}
