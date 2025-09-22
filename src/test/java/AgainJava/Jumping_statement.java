package AgainJava;

public class Jumping_statement {

	public void breakstatement() {

		System.out.println("Break statement");  // It will print 1 to 5

		for(int num = 1; num<=10; num++) {
			
			if(num==6) {
				
				break;
			}

			System.out.println(num);
		}

	}

	public void continuestatement() {

		System.out.println("Continue statement");    //6 and 10 is skipped

		for(int num = 1; num<=10; num++) {

			if(num==6 || num==10) {

				continue;
			}
			System.out.println(num);
		}


	}

	public static void main(String[] args) {

		Jumping_statement j = new Jumping_statement();
		j.breakstatement();
		j.continuestatement();

	}

}
