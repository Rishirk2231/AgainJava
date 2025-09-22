package Polymorphism;

public class MethodOverloading {
	
	// Same class in same method name and different parameters
	
	public int add(int a, int b) {
		
		return a+b;
	}
	
	public double sub(double a, int b, double c) {
		
		return a+b*c;
		
	}
	
	public int add(int a, int b, int c, int d) {
		
		return a+b+c*d;
	}

	public static void main(String[] args) {
		
		MethodOverloading m = new MethodOverloading();
		
		int first = m.add(5, 4);
		System.out.println(first);
		
		double second = m.sub(2.5, 5, 3.5);
		System.out.println(second);
		
		int third = m.add(5, 4, 3, 2);
		System.out.println(third);

	}

}
