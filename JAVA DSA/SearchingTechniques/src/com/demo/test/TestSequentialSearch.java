package com.demo.test;

import com.demo.searchingTech.SequentialSearch;

public class TestSequentialSearch {

	public static void main(String[] args) {
		int arr[] = {1,6,9,54,32,9,96,43,28,34};
		SequentialSearch ss = new SequentialSearch();
		int pos = ss.sequentialSearch(arr, 34);
		if (pos!=-1) {
			System.out.println("number found at "+pos);
		}else {
			System.out.println("Number not found");
		}

	}

}
