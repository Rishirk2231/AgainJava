package FinalKeyword;

public final class Parent {    // when used final keyword it can't be used in another class
	
	final int a = 100;   // If final keyword presents in variable we can't change or modify another time in variable using
	
	public void display() {  //  After declared final it can't be used in another class
		
	   System.out.println("Parent class");
	   System.out.println(a);
	}
	
	
	public static void main(String[] args) {
		Parent p = new Parent();
		p.display();
		//System.out.println(p.a=98);
	}
	
}
