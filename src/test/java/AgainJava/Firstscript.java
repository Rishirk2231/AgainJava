package AgainJava;

public class Firstscript {

	int a = 10;  // variable declaration or instance variables  and this is global variable
	
	public void display() {      //methods  or instance methods
		
		int b = 12;              // Local variable
		System.out.println(a);   // Global variable  
		System.out.println(b);   // Local variable or instance variable
		
	}
	
	public void show() {
		System.out.println(a);    // Global variable calling b couldn't able to call coz of in another method
		
	}
	
	public static void main(String[] args) {     // main method
		

		Firstscript f = new Firstscript();      // object creation
		System.out.println("Calling an method ");
		f.display();                            // method call using object
		System.out.println(f.a); 
		f.show();
		System.out.println("Global variable " + f.a);   // Using concatenation
		
	}

}
