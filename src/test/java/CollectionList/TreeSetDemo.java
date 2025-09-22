package CollectionList;

import java.util.Iterator;
import java.util.*;

public class TreeSetDemo {

	public static void main(String[] args) {
		
		TreeSet<Object> a = new TreeSet<>();  // If we want all means we can give object instead of integer
		
		// It will not allow null values or in single quotes like '9' or 'r' or true or false it will accept only in double quotes and null is not allowed only double quotes only worked and no duplicates

		a.add("Rishi");
		a.add("Rishi");
		a.add("9");
		//a.add(true);
		a.add("5.4");
		//a.add(null);
		a.add("r");
		a.add("Rishi");
		
		System.out.println(a);
		
		boolean contains = a.contains("Rishi");   // True, check that value is in or not
		System.out.println(contains);
		
		int size = a.size();
		System.out.println(size);   //6 coz its not index based not able to do get with index value
		
		//a.remove(true);
		System.out.println(a);
		
		Object[] arr = a.toArray();    //--> now we can changed to array now its possible to do for loop
		
		
		System.out.println();
		System.out.println("For loop");
		// For loop
		for(int i1=0; i1<arr.length; i1++) {   // For list we can use size in for loop but in set its in array so we are giving length ans as well as arr[i] instead of get
			
			System.out.println(arr[i1]);
		}
		
		System.out.println();
		System.out.println("Enhance For loop");
		//Enhance for loop
		for(Object h : a) {
			
			System.out.println(h);
		}
		
		System.out.println();
		System.out.println("Reverse For loop");
		//Enhance for loop
		for(int j=arr.length-1; j>=0; j--) {
			
			System.out.println(arr[j]);
		}
		
		System.out.println();
		System.out.println("Using iterator method");
		
		Iterator<Object> r = a.iterator();
		while(r.hasNext()) {
			
			System.out.println(r.next());
		}
		
		System.out.println();
		System.out.println("Lambda expression");
		
		a.forEach(k->System.out.println(k));

	}

}
