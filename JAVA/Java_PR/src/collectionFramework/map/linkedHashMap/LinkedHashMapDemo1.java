package collectionFramework.map.linkedHashMap;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class LinkedHashMapDemo1 {

	public static void main(String[] args) {
		LinkedHashMap<String, Integer> l1 = new LinkedHashMap<>();
//		Add Elements
		l1.put("Gaurav", 76);
		l1.put("Om", 77);
		l1.put("Pari", 86);
		l1.put("Pranav", 86);
		l1.put("Gauri", 78);
		l1.put("Harsh", 76);
		System.out.println(l1);
		
//		Access elements
		System.out.println(l1.get("Om"));
		
		
//		remove element
		l1.remove("Pari");
		System.out.println(l1);
		
		
		System.out.println(l1.containsKey("Om"));
		System.out.println(l1.containsValue(86));
		
		
		System.out.println(l1);//print the list of keys and values pair
		
		for (String elements : l1.keySet()) {//print only the keys
			System.out.println(elements);
		}
		
		for (Integer elements : l1.values()) {//print only the Values
			System.out.println(elements);
		}
		
		for (String elements : l1.keySet()) {//print both keys and values
			System.out.println("Key: "+elements+" values: "+l1.get(elements));
		}
		
		for (Entry<String, Integer> elements : l1.entrySet()) {//print both keys and values
			System.out.println(elements);
		}
		
		l1.clear();
		System.out.println(l1);
		

	}

}
