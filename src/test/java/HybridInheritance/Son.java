package HybridInheritance;

public class Son extends Father{

	public void sonbike() {

		System.out.println("Son bike");
	}

	public void soncar() {

		System.out.println("Son Car");
	}

	public static void main(String[] args) {

		Son s = new Son();
		s.sonbike();
		s.soncar();
		s.fatherbike();
		s.fathercar();
		s.grandbike();
		s.grandcar();
	}
}
