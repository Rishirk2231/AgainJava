package Abstraction;

public class Child extends Father{
	
	public void sonbike() {
		
		System.out.println("Son bike");
		
	}

	@Override
	public void fathercar() {
		
		System.out.println("Father car");   //Abstract class
		
	}
	
	public static void main(String[] args) {
		
		Child c = new Child();
		c.sonbike();
		c.fatherbike();
		c.fathercar();
		
		//Father f = new Father();    Same like interface not create an object for abstract class
	}

}
