package collectionFramework.set.treeSet;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo1 {
	public static void main(String[] args) {
		TreeSet<Integer> s1 = new TreeSet<>();
		s1.add(1);
		s1.add(11);
		s1.add(9);
		s1.add(3);
		s1.add(14);
		s1.add(14);
		System.out.println("Elements: "+s1);
		
		s1.remove(14);
		System.out.println("Elements: "+s1);
		
		System.out.println(s1.first());
		System.out.println(s1.last());
		
		System.out.println(s1.ceiling(4));//returns closest greatest element in the list
		System.out.println(s1.floor(4));//returns closest smallest element in the list
		
		System.out.println(s1.higher(10));//return closest highest element
		System.out.println(s1.lower(10));//returns closest lowest element
		
		System.out.println(s1.pollFirst());//retrieve and remove the lowest(first) element.
		System.out.println(s1.pollLast());//retrieve and remove the highest(last) element.
		System.out.println("Elements: "+s1);
		
		
		
		
		
	}

}
