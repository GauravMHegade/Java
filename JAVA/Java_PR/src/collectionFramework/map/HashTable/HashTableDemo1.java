package collectionFramework.map.HashTable;

import java.util.Hashtable;
import java.util.Map.Entry;

public class HashTableDemo1 {

	public static void main(String[] args) {
		Hashtable<Integer, String> h1 = new Hashtable<Integer, String>();
//		Add Elements
		h1.put(76, "Gaurav");
		h1.put(77, "Om");
		h1.put(86, "Pari");
		h1.put(86, "Pranav");
		h1.put(78, "Gauri");
		h1.put(76, "Harsh");
		System.out.println(h1);
		
//		Access elements
		System.out.println(h1.get("Om"));
		
		
//		remove element
		h1.remove("Pari");
		System.out.println(h1);
		
		
		System.out.println(h1.containsKey("Om"));
		System.out.println(h1.containsValue(86));
		
		
		System.out.println(h1);//print the list of keys and values pair
		
		for (Integer elements : h1.keySet()) {//print only the keys
			System.out.println(elements);
		}
		
		for (String elements : h1.values()) {//print only the Values
			System.out.println(elements);
		}
		
		for (Integer elements : h1.keySet()) {//print both keys and values
			System.out.println("Key: "+elements+" values: "+h1.get(elements));
		}
		
		for (Entry<Integer, String> elements : h1.entrySet()) {//print both keys and values
			System.out.println(elements);
		}
		
		h1.clear();
		System.out.println(h1);
	}

}
