package com.demo.test;

import com.demo.services.TwoDArrayServices;

public class Test2DArray {

	public static void main(String[] args) {
		int arr[][] = new int[3][4];
		TwoDArrayServices.acceptData(arr);
		TwoDArrayServices.displayData(arr);

	}

}
