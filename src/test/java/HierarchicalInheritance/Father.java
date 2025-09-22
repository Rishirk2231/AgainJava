package HierarchicalInheritance;

public class Father {

	public void fatherbike() {

		System.out.println("Father bike");
	}

	public void fathercar() {

		System.out.println("Father car");
	}

	public static void main(String[] args) {
		
		Father f = new Father();
		f.fatherbike();
		f.fathercar();
	}
}
