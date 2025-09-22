package AccessModifiersProtected;

import AccessModifiers.ProtectedParent;

public class Protected extends ProtectedParent{
	
	// Gets method from another package using protected using extends keyword only in child class its possible

	public static void main(String[] args) {
		
		Protected p = new Protected();
		p.display();
		System.out.println(p.a);

	}

}
