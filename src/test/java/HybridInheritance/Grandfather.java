package HybridInheritance;

public class Grandfather {

	public void grandcar() {

		System.out.println("Grandfather car");
	}

	public void grandbike() {

		System.out.println("Grandfather bike");
	}

	public static void main(String[] args) {
		
		Grandfather g = new Grandfather();
		g.grandbike();
		g.grandcar();


	}

}
