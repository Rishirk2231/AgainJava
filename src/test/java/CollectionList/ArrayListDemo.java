package CollectionList;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		//ArrayList<Integer> a = new ArrayList<>(); Wrapper class
		
		ArrayList<Object> a = new ArrayList<>();  // If we want all means we can give object instead of integer
		
		a.add("Rishi");
		a.add("Rishi");
		a.add(9);
		a.add(true);
		a.add(5.4);
		a.add(null);
		a.add('r');
		a.add("Rishi");
		
		System.out.println(a);  // [Rishi, Rishi, 9, true, 5.4, null, r]  Printing in index based and in duplicate and printing in ascending and null values accepted
		
		int i = a.indexOf(9);
		System.out.println(i);  //2 2nd index 
		
		int lastIndexOf = a.lastIndexOf("Rishi");
		System.out.println(lastIndexOf);  //7 last index name only its take and come
		
		Object object = a.get(6);
		System.out.println(object);  //r What index we needed that gets
		
		int size = a.size();
		System.out.println(size);  //8 full index displays how much
		
		Object remove = a.remove(4);
		System.out.println(remove);  //5.4 index is removed
		
		System.out.println(a);  // [Rishi, Rishi, 9, true, null, r, Rishi]  --> 5.4 is removed
		
		Object set = a.set(3, "false");
		System.out.println(set);  // Third index ws change from true to false
		
		System.out.println(a); // [Rishi, Rishi, 9, false, null, r, Rishi]
		
		ArrayList<Object> b = new ArrayList<>();
		b= (ArrayList)a.clone();
		
		System.out.println(b);   // [Rishi, Rishi, 9, false, null, r, Rishi]
		
		b.clear();
		System.out.println(b);  //[]  after clear it shows only array blocks
		
		System.out.println();
		System.out.println("For loop");
		// For loop
		for(int i1=0; i1<a.size(); i1++) {   // For list we always used to put a.get(i) for normal we can use a(i)
			
			System.out.println(a.get(i1));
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
		for(int j=a.size()-1; j>=0; j--) {
			
			System.out.println(a.get(j));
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
