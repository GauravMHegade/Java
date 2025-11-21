package com.demo.sort;

import java.util.Arrays;

public class BubbleSort {
	public void bubbleSort(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = 1; j < arr.length-i; j++) {
				if (arr[j-1]>arr[j]) {
					int temp = arr[j-1];
					arr[j-1] = arr[j];
					arr[j] = temp;
				}
				
			}
			
		}System.out.println("Bubble Sort: ");
		System.out.println(Arrays.toString(arr));
	}
	
	
	public void bubbleSort(String arr[]) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = 1; j < arr.length-i; j++) {
				if (arr[j-1].compareTo(arr[j])>0) {
					String temp = arr[j-1];
					arr[j-1] = arr[j];
					arr[j] = temp;
				}
				
			}
			
		}System.out.println("Bubble Sort: ");
		System.out.println(Arrays.toString(arr));
	}
}
