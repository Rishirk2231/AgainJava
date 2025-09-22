package AgainJava;

public class Looping_statements {

	public void whileloop() {

		int num = 10;

		while(num<=20) {

			System.out.println(num);
			num++;
		}
		System.out.println("While loop completed");

	}

	public void dowhileloop() {

		int num = 10;

		do {

			System.out.println(num);
			num++;
		}while(num<=20);

		System.out.println("Do While loop completed");
	}

	public void forloop() {


		// Printing 0 to 10
		for(int num=0; num<=10; num++ ) {

			System.out.println(num);
		}
		System.out.println("Now printing in reverse");

		// Printing 10 to 0
		for(int num=10; num>=0; num-- ) {

			System.out.println(num);
		}
	}

	public void evenodd() {

		System.out.println("Print even or odd");

		int num = 8;

		if(num%2==0) {
			System.out.println("Print even");
		}
		else {

			System.out.println("Print odd");
		}

	}

	public void primenumber() {

		System.out.println("Prime number");

		for(int num=1; num<=100; num++) {

			if(num%2==0) {

				System.out.println("Prime numbers:" + num);

			}
			else {
				System.out.println("Not prime number:" + num);
			}

		}

	}

	public void first10numbers() {

		System.out.println("First 10 numbers ");    // 0+1 = 1 again loop mind 1 + 2 = 3 again loop now mind is 3 and 3+3 = 6
		int mind = 0;

		for(int num=1; num<=10; num++) {

			mind = mind + num;
		}
		System.out.println(mind);

	}

	public void factorial() {

		System.out.println("Factorial ");    // 0*1 = 1 again loop mind 1 * 2 = 2 again loop now mind is 2 and 2*3 = 6
		int mind = 1;

		for(int num=1; num<=5; num++) {

			mind = mind * num;
			System.out.println(mind);
		}

	}

	public void checkmark() {

		System.out.println("Check mark ");    

		int mark = 98;

		if(mark>=91 && mark<=99) {

			System.out.println("Print A grade");
		}
		else if(mark>=80 && mark<=90) {

			System.out.println("Print B grade");
		}
		else if(mark>=70 && mark<=79) {

			System.out.println("Print C grade");
		}
		else if(mark>=60 && mark<=69) {

			System.out.println("Print D grade");
		}
		else if(mark>=50 && mark<=59) {

			System.out.println("Print E grade");
		}
		else {
			System.out.println("No grade :(");
			
		}


	}

	public static void main(String[] args) {

		Looping_statements l = new Looping_statements();
		l.whileloop();
		l.dowhileloop();
		l.forloop();
		l.evenodd();
		l.primenumber();
		l.first10numbers();
		l.factorial();
		l.checkmark();

	}

}
