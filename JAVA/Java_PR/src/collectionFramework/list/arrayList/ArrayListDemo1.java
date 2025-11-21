package collectionFramework.list.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ArrayListDemo1 {

	public static void main(String[] args) {
		//Create ArrayList
//		ArrayList<Integer> a1 = new ArrayList<Integer>();// this is tied to arraylist only
		List<Integer> a1 = new ArrayList<Integer>();//but when we implement like this, after you can change the a1(a1 = new LinkedList<>();//now a1 will use the LinkedList)
//		a1 = new LinkedList<>();//now a1 will use the LinkedList

//		insertion Operation
		a1.add(23);
		a1.add(33);
		a1.add(23);
		a1.add(33);
		a1.add(23);
		a1.add(33);
		a1.add(2,100);//you can also add the elements at specified index
		System.out.println("Elements in list: " + a1);
		System.out.println("Size is: " + a1.size());

		List<Integer> l2 = new ArrayList<Integer>();
		l2.add(1);
		l2.add(2);

		// a1.addAll(l2);//add the l2 list to the a1 list at the end
		a1.addAll(0, l2);// add the l2 list to the 0th index
		System.out.println("Elements in list: " + a1);
		System.out.println("Size is: " + a1.size());

//		Access elements
		System.out.println("The element is: "+a1.get(0));//return the element present at index 0
		
		
		
		
//		Delete operation
		a1.remove(1);// remove element at index 1
		a1.remove(Integer.valueOf(33));// remove 33 from list if it is present
		System.out.println("Elements in list: " + a1);
		System.out.println("Size is: " + a1.size());

//		Update Operation
		a1.set(2, 54);// update element at index 2 to 54
		System.out.println("Elements in list: " + a1);
		System.out.println("Size is: " + a1.size());

//		Iterate through Elements

		System.out.println(a1);// shows a list

		for (int i = 0; i < a1.size(); i++) {// shows element through iterate using for loop
			System.out.println(a1.get(i));
		}
		
		for (Integer element : a1) {// shows element through iterate using forEach loop
			System.out.println(element);
		}

		System.out.println(a1.contains(33));// returns true or false, if element is present returns true otherwise false

		
		a1.clear();//will empty the list
		System.out.println("Elements in list: " + a1);
		System.out.println("Size is: " + a1.size());
	}

}
