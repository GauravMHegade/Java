package collectionFramework.list.vector;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Vector;

public class VectorDemo1 {

	public static void main(String[] args) {
		
		List<Integer> v1 = new Vector<>();
		System.out.println("Size is: "+v1.size());
		System.out.println("Capacity is: "+((Vector<Integer>) v1).capacity());
		
//		Insertion
		v1.add(1);
		v1.add(2);
		v1.add(1);
		v1.add(3);
		v1.add(4);
		
		v1.add(1,100);//insert element 100 at index 1
		
		
		List<Integer> v2 = new Vector<>();
		v2.add(111);
		v2.add(222);
		v2.add(333);
//		v1.addAll(v2);//add list at the end
		v1.addAll(3,v2);//add list at index 3
		
		System.out.println("Elements: "+v1);

		
//		remove
		v1.remove(0);//remove element at index 0
		v1.remove(Integer.valueOf(100));//remove element 100 if it is present, from list
		System.out.println("Elements: "+v1);
		
		
//		access elements
		System.out.println("Element at index 1 is "+v1.get(1));//returns the element at index 1
		
		
//		update
		v1.set(3, 12345);//update the element present at index 3 to 12345
		System.out.println("Elements: "+v1);
		
		
//		clear
		v1.clear();//will empty the array
		System.out.println("Elements: "+v1);
		System.out.println("Size is: "+v1.size());
		System.out.println("Capacity is: "+((Vector<Integer>) v1).capacity());
	}

}
