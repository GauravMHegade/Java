package com.demo.searchingTech;
public class BinarySearch {
	
	//Non recursive binary search
	public int binarySearch(int arr[],int searchKey) {
		int low = 0;
		int high = arr.length-1;
		int count = 0;
		while(low<=high) {
			int mid = (high+low)/2;
			count++;
			if (arr[mid] == searchKey) {
				System.out.println("Element found in "+count+" comparisons");
				return mid;
			}
			if (searchKey<mid) {
				high = mid-1;
			}else {
				low = mid+1;
			}
		}
		System.out.println("Comparisons are: "+count);
		return -1;
	}
	
	
	//recursive binary search
	public int binarySearchRecursive(int arr[], int searchKey, int low, int high) {
		
		if (low<=high) {
			int mid = (low+high)/2;
			if (arr[mid] == searchKey) {
				return mid;
			}else if (searchKey < arr[mid]) {
				return binarySearchRecursive(arr, searchKey, low, mid-1);
			}else {
				return binarySearchRecursive(arr, searchKey, mid+1, high);
			}
		}
		
		return -1;
	}
}



















