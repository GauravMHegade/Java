package com.demo.tree;

public class BinarySearchTree {

	Node root;
	class Node{
		int data;
		Node left;
		Node right;
		public Node(int data) {
			this.data = data;
			left = null;
			right = null;
		}
		
	}
	public BinarySearchTree() {
		root = null;
	}
	
	public void insertNode(int data) {
		root = insertdata(root,data);
	}
	private Node insertdata(Node root, int data) {
		Node newnode = new Node(data);
		if (root == null) {
			root = newnode;
			return root;
		}else {
			if (data<root.data) {
				root.left = insertdata(root.left, data);
			}else {
				root.right = insertdata(root.right, data);
			}
		}return root;
		
	}
	
	
	
	public void inorder() {
		inorderTraversal(root);
		System.out.println();
	}

	private void inorderTraversal(Node root) {
		if (root!=null) {
			inorderTraversal(root.left);
			System.out.println(root.data);
			inorderTraversal(root.right);
		}
		
	}
	
	
	public void preorder() {
		preorderTraversal(root);
		System.out.println();

	}

	private void preorderTraversal(Node root) {
		if (root!=null) {
			System.out.println(root.data);
			preorderTraversal(root.left);
			preorderTraversal(root.right);
		}
		
	}
	
	
	public void postorder() {
		postorderTraversal(root);
		System.out.println();

	}

	private void postorderTraversal(Node root) {
		if (root!=null) {
			postorderTraversal(root.left);
			postorderTraversal(root.right);
			System.out.println(root.data);
		}
		
	}

	
	
	
}
