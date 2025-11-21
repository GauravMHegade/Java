package collectionFramework.set.hashSet;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo1 {

	public static void main(String[] args) {
		Set<Integer> s2 = new HashSet<>();
		s2.add(12);
		s2.add(10);
		s2.add(13);
		s2.add(12);
		s2.add(9);
		System.out.println("Elements: " + s2);
		System.out.println("Size: " + s2.size());

		s2.remove(10);// remove the element 10 from the list if its present
		System.out.println("Elements: " + s2);
		System.out.println("Size: " + s2.size());

		System.out.println(s2.contains(12));// It checks whether the specified Element is present in the list or not. If the object has been found it returns true else false.
		System.out.println(s2.isEmpty());// Returns true if there is no element present in the Set.

		s2.clear();//empty the set
		System.out.println("Elements: " + s2);
		System.out.println("Size: " + s2.size());
	}

}
