package collectionFramework.set.linkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetDemo1 {

	public static void main(String[] args) {
		Set<Integer> s1 = new LinkedHashSet<Integer>();
		s1.add(1);
		s1.add(11);
		s1.add(9);
		s1.add(3);
		s1.add(14);
		s1.add(14);
		System.out.println("Elements: "+s1);
		
		s1.remove(14);// remove the element 10 from the list if its present
		System.out.println("Elements: " + s1);
		

		System.out.println(s1.contains(11));// It checks whether the specified Element is present in the list or not. If the object has been found it returns true else false.
		System.out.println(s1.isEmpty());// Returns true if there is no element present in the Set.

		s1.clear();//empty the set
		System.out.println("Elements: " + s1);
		
		
		
		
		

	}

}
