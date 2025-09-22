package Polymorphism;

public class MethodOverrideFather {
	
	public void fatherbike() {
		
		System.out.println("Father bike");
	}
	
	public void fortunercar() {
		
		System.out.println("Father car");
	}

	public static void main(String[] args) {
		
		MethodOverrideFather m = new MethodOverrideFather();
		m.fatherbike();
		m.fortunercar();

	}

}
