package collectionFramework.list.linkedList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo1 {

	public static void main(String[] args) {
		List<Integer> l1 = new LinkedList<>();
//		insertion Operation
		l1.add(23);
		l1.add(33);
		l1.add(23);
		l1.add(33);
		l1.add(23);
		l1.add(33);
		System.out.println("Elements in list: " + l1);
		System.out.println("Size is: " + l1.size());

		List<Integer> l2 = new ArrayList<Integer>();
		l2.add(1);
		l2.add(2);

		// l1.addAll(l2);//add the l2 list to the l1 list at the end
		l1.addAll(0, l2);// add the l2 list to the 0th index
		System.out.println("Elements in list: " + l1);
		System.out.println("Size is: " + l1.size());

//		Access elements
		System.out.println("The element is: "+l1.get(0));//return the element present at index 0
		
		
		
		
//		Delete operation
		l1.remove(1);// remove element at index 1
		l1.remove(Integer.valueOf(33));// remove 33 from list if it is present
		System.out.println("Elements in list: " + l1);
		System.out.println("Size is: " + l1.size());

//		Update Operation
		l1.set(2, 54);// update element at index 2 to 54
		System.out.println("Elements in list: " + l1);
		System.out.println("Size is: " + l1.size());

//		Iterate through Elements

		System.out.println(l1);// shows a list

		for (int i = 0; i < l1.size(); i++) {// shows element through iterate
			System.out.println(l1.get(i));
		}

		System.out.println(l1.contains(33));// returns true or false, if element is present returns true otherwise false

		
		l1.clear();//will empty the list
		System.out.println("Elements in list: " + l1);
		System.out.println("Size is: " + l1.size());
	}

}

