package ThisvsSuper;

import HierarchicalInheritance.Father;

public class Child extends Parent {
	
	public Child() {
		
		super();        // Calling father constructor
	}
	
	public void childbike() {
		 
		super.methodname();         // Calling father methodname
		System.out.println(super.a);  // Calling father variable
		
		System.out.println("Child property");
		
	}

	public static void main(String[] args) {
		
		Child c = new Child();  // Constructor calls
		c.childbike();
		
		// This is for access modifiers access from another package and another class methods
		Father f = new Father();
		f.fatherbike();
		f.fathercar();

	}

}
