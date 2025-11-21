package collectionFramework.map.treeMap;

import java.util.Map.Entry;
import java.util.TreeMap;

public class TreeMapDemo1 {

	public static void main(String[] args) {
		TreeMap<Integer, String> t1 = new TreeMap<Integer, String>();
		
//		Add Element
		t1.put(1, "Gaurav");
		t1.put(2, "Harsh");
		t1.put(3, "Om");
		t1.put(4, "Pranav");
		System.out.println(t1);
		
//		Access Element
		System.out.println(t1.get(1));
		
//		remove element
		t1.remove(3);
		System.out.println(t1);
		
		System.out.println(t1.firstKey());
		System.out.println(t1.lastKey());
		
		System.out.println(t1.ceilingKey(4));//returns closest greatest element in the list
		System.out.println(t1.floorKey(4));//returns closest smallest element in the list
		
		System.out.println(t1.higherKey(10));//return closest highest element
		System.out.println(t1.lowerKey(10));//returns closest lowest element
		
//		System.out.println(t1.pollFirstEntry());//retrieve and remove the lowest(first) element.
//		System.out.println(t1.pollLastEntry());//retrieve and remove the highest(last) element.
		System.out.println("Elements: "+t1);
		
		
		//		Iterate
		System.out.println(t1);//print the list of keys and values pair
		
		for (Integer elements : t1.keySet()) {//print only the keys
			System.out.println(elements);
		}
		
		for (String elements : t1.values()) {//print only the Values
			System.out.println(elements);
		}
		
		for (Integer elements : t1.keySet()) {//print both keys and values
			System.out.println("Key: "+elements+" values: "+t1.get(elements));
		}
		
		for (Entry<Integer, String> elements : t1.entrySet()) {//print both keys and values
			System.out.println(elements);
}

	}

}
