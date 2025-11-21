package com.demo.test;

import com.demo.searchingTech.BinarySearch;

public class TestBinarySearch {

	public static void main(String[] args) {
		int arr[] = {1,4,7,9,12,45,67,89,90,98};
		BinarySearch bs = new BinarySearch();
		int pos = bs.binarySearch(arr, 90);
		if(pos != -1) {
			System.out.println("Search Number found at Position "+pos);
		}else {
			System.out.println("Number not found");
		}
		
		
		int pos1 = bs.binarySearchRecursive(arr, 90, 0, arr.length-1);
		if(pos1 != -1) {
			System.out.println("Search Number found at Position "+pos1);
		}else {
			System.out.println("Number not found");
		}
	}

}
