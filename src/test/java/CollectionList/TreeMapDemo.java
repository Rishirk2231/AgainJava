package CollectionList;

import java.util.Collection;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;

public class TreeMapDemo {

	public static void main(String[] args) {
		
		TreeMap<Integer, String> t = new TreeMap<>();  // Ascending order and in key null not allowed and in values null is allowed
		
		t.put(11, "Pavi");
		t.put(22, "RK");
		t.put(33, "Rishi");
		t.put(44, "Kumar");
		t.put(55, null);
		
		System.out.println(t);
		
	    Set<Integer> h = t.keySet();
	    for(Integer a:h) {
	    	System.out.println(a);
	    }
	    
	    Collection<String> v = t.values();
	    
	    for(String r:v) {
	    	System.out.println(r);
	    }
	    
	    Set<Entry<Integer, String>> ent = t.entrySet();
	    for(Entry<Integer, String> u: ent) {
	    	
	    	System.out.println(u.getKey() + "==" + u.getValue());
	    }

	}

}
