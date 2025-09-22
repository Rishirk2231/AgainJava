package CollectionList;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.Map.Entry;

public class LinkedHashMapDemo {

	public static void main(String[] args) {


		LinkedHashMap<String, Integer> h = new LinkedHashMap<>();

		//Key not allow duplicated but value allows duplicates and random order but linked hashmap was not random order its insertion order

		h.put("Computer", 78);
		h.put("Computer", 89);
		h.put("EVS", 78);
		h.put(null, 78);
		h.put("Science", 78);

		System.out.println(h);

		System.out.println();
		System.out.println("Iterating only the keys");

		Set<String> key = h.keySet();
		for(String a : key) {

			System.out.println(a);  // No duplicates
		}

		System.out.println();
		System.out.println("Iterating only the Values");

		Collection<Integer> values = h.values();
		for(int b : values) {
			System.out.println(b);
		}

		System.out.println();
		System.out.println("Iterating all keys & Values");

		Set<Entry<String,Integer>> entrySet = h.entrySet();

		for(Entry<String,Integer> c : entrySet) {

			System.out.println(c);
			System.out.println(c.getKey() + "==" + c.getValue());
		}

		System.out.println();
		System.out.println("Iterating particular keys & Values with get");

		System.out.println(h.get("Science"));   //78
		System.out.println(h.get("science"));   //null if not there

	}

}
