package HybridInheritance;

public class Daughter extends Father{

	public void daughterbike() {

		System.out.println("Daughter bike");

	}

	public void daughtercar() {

		System.out.println("Daughter car");

	}

	public static void main(String[] args) {
		
		Daughter d = new Daughter();
		d.daughterbike();
		d.daughtercar();
		d.fatherbike();
		d.fathercar();
		d.grandbike();
		d.grandcar();

	}
}
