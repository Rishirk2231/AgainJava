package StaticDemo;

public class StaticDemo {
	
	int id;
	String name;
	static String cname = "SRM";     // --> Will give declaration and initialization at same time
	
	//(OR)
	
	static {               // Initialization
		
		cname = "SRM";     // Static block, All time we want to give as cname for SRM, so we decided to give in static block as cname is SRM in common
	}
	
	//public void display(int a, String b, String c)
	public void display(int id, String name, String cname) {
		
		//we will give like that a and b and c or else we give like in same name with this keyword
		
//		id=a;
//		name=b;
//		cname = c;
		
		this.id=id;
		this.name=name;
		this.cname=cname;
		
		System.out.println("Name of the student:" + name);
		System.out.println("Id of the student:" + id);
		System.out.println("ClgName of the student:" + cname);
		
		System.out.println("**************************");
	}

	public static void main(String[] args) {
		
		StaticDemo s = new StaticDemo();
		//s.display(1, "Ganesh", "PBCE");
		s.display(1, "Ganesh", cname);
		s.display(3, "Rishi", cname);
		s.display(5, "Vicky", cname);

	}

}
