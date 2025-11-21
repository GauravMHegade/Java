package com.demo.test;

import com.demo.tree.BinarySearchTree;

public class TestBinarySearchTree {

	public static void main(String[] args) {
		BinarySearchTree bst = new BinarySearchTree();
		bst.insertNode(50);
		bst.insertNode(40);
		bst.insertNode(60);
		bst.insertNode(30);
		bst.insertNode(35);
		bst.insertNode(55);
		bst.insertNode(65);
		bst.preorder();
		bst.inorder();
		bst.postorder();
	}

}
