package AccessModifiers;

public class Private {
	
	// Private class only accessible in same class
	
	//Public access modifiers example return in thivssuper class in child go and see there
	
	private int a = 100;
	
	private void method() {
		
		System.out.println("Private method");
	}

	public static void main(String[] args) {
		
		Private p = new Private();
		p.method();
		System.out.println(p.a);

	}

}
