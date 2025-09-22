package AgainJava;

public class Methods {

	public void method1() {

		System.out.println("Method name without parameters");    // Method name without parameters

	}

	public void method2(int a, int b) {

		System.out.println("Method name with parameters");

		System.out.println(a+b);    // Method name with parameters
	}

	public int method3() {

		System.out.println("Method name without parameters with return type");

		int a = 10, b=20;

		return a+b;

	}

	public int method4(int a, int b) {

		System.out.println("Method name with parameters with return type");
		return a*b;

	}

	public static void main(String[] args) {

		Methods m = new Methods();

		m.method1();
		m.method2(5,6);
		int mm = m.method3();
		System.out.println(mm);
		int mmm = m.method4(5, 10);
		System.out.println(mmm);

	}

}
