package collectionFramework.map.hashMap;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapDemo1 {

	public static void main(String[] args) {
		HashMap<Integer, String> m1 = new HashMap<Integer, String>();
		
//		Add items
		m1.put(1, "Gaurav");
		m1.put(2, "Om");
		m1.put(3, "Pranav");
		m1.put(4, "Harsh");
		System.out.println(m1);
		
//		Access elements
		System.out.println(m1.get(4));
		
//		remove element
		m1.remove(3);
		System.out.println(m1);
		
		System.out.println(m1.size());
		
		
		
		
//		Iterate
		System.out.println(m1);//print the list of keys and values pair
		
		for (Integer elements : m1.keySet()) {//print only the keys
			System.out.println(elements);
		}
		
		for (String elements : m1.values()) {//print only the Values
			System.out.println(elements);
		}
		
		for (Integer elements : m1.keySet()) {//print both keys and values
			System.out.println("Key: "+elements+" values: "+m1.get(elements));
		}
		
		for (Entry<Integer, String> elements : m1.entrySet()) {//print both keys and values
			System.out.println(elements);
		}
	}

}
