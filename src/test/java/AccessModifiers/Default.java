package AccessModifiers;

class Default {
	
	// It accessible only within the package
	
	int a = 100;
	
	void defaultmethod() {
		
		System.out.println("Default Method");
	}

	public static void main(String[] args) {
		
		Default d = new Default();
		d.defaultmethod();
		System.out.println(d.a);

	}

}
