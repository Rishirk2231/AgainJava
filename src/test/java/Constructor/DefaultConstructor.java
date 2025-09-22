package Constructor;

public class DefaultConstructor {
	
	int a;             // Variable declaration
	
	public DefaultConstructor() {                   // Default Constructor
		
		System.out.println("This is my default constructor");
		a = 10;                                    // variable initialization
	}
	
	public void display() {
		
		System.out.println(a);
	}
	
	public static void main(String[] args) {
		DefaultConstructor d = new DefaultConstructor();
		d.display();
		
	}

}
