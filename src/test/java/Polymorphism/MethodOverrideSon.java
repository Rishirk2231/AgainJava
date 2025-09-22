package Polymorphism;

public class MethodOverrideSon extends MethodOverrideFather {
	
	public void sonbike() {
		
		System.out.println("Son's bike");
	}
	
	public void fortunercar() {
		
		System.out.println("Son fortuner car");
	}

	public static void main(String[] args) {
		
		MethodOverrideSon s = new MethodOverrideSon();
		s.sonbike();
		s.fortunercar();
		
		System.out.println();
		
		MethodOverrideFather m = new MethodOverrideFather();
		m.fatherbike();
		m.fortunercar();
		
		System.out.println();
		
		System.out.println("Upcasting");
		
		MethodOverrideFather m1 = new MethodOverrideSon();   //UPCASTING
		m1.fatherbike();
		m1.fortunercar();  // Son fortuner car
		
//		MethodOverrideSon m2 =  new MethodOverrideFather();   // This is invalid

	}

}
