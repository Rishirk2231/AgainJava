package MultilevelInheritance;


public class Child extends Father {

	public void sonbike() {

		System.out.println("Son bike");
	}

	public void soncar() {

		System.out.println("Son Car");
	}

	public static void main(String[] args) {

		Child c = new Child();
		c.sonbike();
		c.soncar();
		c.fatherbike();
		c.fathercar();
		c.grandfatherbike();
		c.grandfathercar();


	}

}
