import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class TestOnedArray {
	public static void acceptData(int arr[]) {
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < arr.length; i++) {
			System.out.print("Enter Marks: ");
			arr[i] = sc.nextInt();
		}
	}

	public static void displaydata(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			System.out.println("Marks " + (i + 1) + " : " + arr[i]);
		}
//		for (int mark : arr) {
//			System.out.println(mark);
//		}

//		Arrays.stream(arr).forEach(System.out::println);
	}

	public static void findMax(int arr[]) {
		int max = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (max < arr[i]) {
				max = arr[i];
			}
		}
		System.out.println("Maximum Marks: " + max);
	}

	public static void findMin(int arr[]) {
		int min = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (min > arr[i]) {
				min = arr[i];
			}
		}
		System.out.println("Minimum Marks: " + min);
	}

	public static boolean searchMarks(int arr[]) {
		boolean check = false;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Marks to Search: ");
		int searchKey = sc.nextInt();
		for (int i = 0; i < arr.length; i++) {
			if (searchKey == arr[i]) {
				check = true;
				break;
				// return check;
				// System.out.println("Marks Found");
				// break;
			}
//			else 
//			{
//				check = false;
//				//return false;
//				//System.out.println("Marks Not Found");
//				//break;
//			}
		}
		return check;
	}

	public static int[] findAllOccurrences(int arr[]) {
		int newArr[] = new int[arr.length];
		int j = 0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter marks ti find the occurrence of it: ");
		int num = sc.nextInt();
		for (int i = 0; i < arr.length; i++) {
			if (num == arr[i]) {
				newArr[j] = arr[i];
				j++;
			}
		}
		return newArr;

	}

//	add all values of array and retun sum of numbers==================================

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of Array");
		int size = sc.nextInt();
		int marks[] = new int[size];
		acceptData(marks);
		displaydata(marks);
		findMax(marks);
		findMin(marks);
		if (searchMarks(marks)) {
			System.out.println("Found");
		} else {
			System.out.println("Not found");
		}

		int occurrencesArr[] = findAllOccurrences(marks);
		for (int i = 0; i < occurrencesArr.length; i++) {
			System.out.println(occurrencesArr[i]);
			
		}

	}

}
