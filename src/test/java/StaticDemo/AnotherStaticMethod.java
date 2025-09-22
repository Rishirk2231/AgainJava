package StaticDemo;

public class AnotherStaticMethod {

	static int b = 10;

	public static void display() {

		System.out.println("Static method");
	}

	public static void display1() {

		System.out.println("Another Static method");
	}

	public static void main(String[] args) {

		//AnotherStaticMethod a = new AnotherStaticMethod();

		display1();    // --> We can call with only method name without class name
		AnotherStaticMethod.display();  // Calling with class name coz of method is in static in same class, so we don't want to create object
		System.out.println(AnotherStaticMethod.b);   // Calling with class name coz of variable is in static in same class, so we don't want to create object

	}

}
