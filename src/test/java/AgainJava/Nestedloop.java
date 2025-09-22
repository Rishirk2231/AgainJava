package AgainJava;

public class Nestedloop {


	public void square() {

		for(int row=1; row<=5; row++) {

			for(int col=1; col<=5; col++) {

				System.out.print("* ");

			}
			System.out.println();
		}

		System.out.println();

	}

	public void another() {

		for(int row=1; row<=5; row++) {

			for(int col=1; col<=5; col++) {

				if((row%2==0 && col%2==0  || row%2==1 && col%2==1)) {

					System.out.print("* ");
				}
				else {
					System.out.print(" ");
				}

			}
			System.out.println();
		}
		System.out.println();

	}

	public void another1() {

		for(int row=1; row<=5; row++) {

			for(int col=1; col<=5; col++) {

				if((row%2==0 && col%2==1  || row%2==1 && col%2==0)) {

					System.out.print("* ");
				}
				else {
					System.out.print(" ");
				}

			}
			System.out.println();
		}
		System.out.println();
	}

	public void another2() {

		for(int row=1; row<=5; row++) {                   

			for(int col=1; col<=5; col++) {

				if(row==1 || row==5  || col==1 || col==5 || row==3 && col==3 || row==2 && col==2 || row==4 && col==4) {

					System.out.print("* ");
				}
				else {
					System.out.print("  ");  //2 spaces
				}

			}
			System.out.println();
		}
		System.out.println();
	}

	public void another3() {

		for (int i = 0; i < 3; i++) {
			System.out.println("**********************");
		}

		// Printing the white band with Ashoka Chakra
		for (int i = 0; i < 2; i++) {
			System.out.println("*******   *   *******"); // Center '*' represents Ashoka Chakra
		}

		// Printing the green band (bottom band)
		for (int i = 0; i < 3; i++) {
			System.out.println("**********************");
		}


	}

	public static void main(String[] args) {

		Nestedloop n = new Nestedloop();
		n.square();
		n.another();
		n.another1();
		n.another2();
		n.another3();

	}

}
