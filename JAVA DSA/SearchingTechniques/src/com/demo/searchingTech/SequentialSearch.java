package com.demo.searchingTech;

public class SequentialSearch {
	public int sequentialSearch(int arr[], int searchKey) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]==searchKey) {
				return i;
			}
		}
		return -1;
	}
}
