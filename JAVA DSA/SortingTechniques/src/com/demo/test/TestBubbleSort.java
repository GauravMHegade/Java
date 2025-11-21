package com.demo.test;

import com.demo.sort.BubbleSort;

public class TestBubbleSort {

	public static void main(String[] args) {
		BubbleSort bs = new BubbleSort();
		int arr[] = {1,6,9,54,32,9,96,43,28,34};
		bs.bubbleSort(arr);
		String[] names = {"gaurav", "amit", "raj", "kiran", "sanjay"};
		bs.bubbleSort(names);

	}

}
