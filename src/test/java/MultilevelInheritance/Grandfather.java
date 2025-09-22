package MultilevelInheritance;


public class Grandfather {

	public void grandfatherbike() {

		System.out.println("GrandFather bike");
	}

	public void grandfathercar() {

		System.out.println("GrandFather car");
	}

	public static void main(String[] args) {

		Grandfather f = new Grandfather();
		f.grandfatherbike();
		f.grandfathercar();
	}

}
