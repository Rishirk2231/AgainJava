package Constructor;

public class ParameterizedConstructor {
	
	int a;
	
	public ParameterizedConstructor() {
		
		this(20,10);
		System.out.println("Starts here");
		a=10;
			
	}

	public ParameterizedConstructor(int a, int b) {

		this(10,20,30);
		System.out.println(a+b);
	}

	public ParameterizedConstructor(int a, int b, int c) {

		this(2.4, 2);
		System.out.println(a+b+c);
	}

	public ParameterizedConstructor(double a, int b) {

		this("Welcome", "Guys");
		System.out.println(a+b);
	}

	public ParameterizedConstructor(String a, String b) {

		System.out.println(a+b);
	}
	
	
	public static void main(String[] args) {
		
		ParameterizedConstructor p = new ParameterizedConstructor();
//		ParameterizedConstructor p1 = new ParameterizedConstructor(10,20,30);
//		ParameterizedConstructor p2 = new ParameterizedConstructor(10.65,20);
//		ParameterizedConstructor p3 = new ParameterizedConstructor("Welcome"," Guys");
		
	}

}
