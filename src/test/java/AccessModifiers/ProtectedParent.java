package AccessModifiers;

public class ProtectedParent {
	
	protected int a = 100;
	
	public void display() {
		
		System.out.println("Protected parent");
	}

	public static void main(String[] args) {
		

		ProtectedParent p = new ProtectedParent();
		p.display();
		System.out.println(p.a);
		
	}

}
