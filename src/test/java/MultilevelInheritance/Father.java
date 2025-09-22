package MultilevelInheritance;

public class Father extends Grandfather{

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
		f.grandfatherbike();
		f.grandfathercar();
	}

}
