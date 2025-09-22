package AgainJava;

public class Conditional_statement {


	int a=10, b=20;

	public void cif() {

		if(a<b) {

			System.out.println("true");

		}

	}

	public void ifelse() {

		int age = 18;

		if((age>=18)) {

			System.out.println("Eligible to vote");

		}
		else {
			System.out.println("Not eligible to vote");
		}

	}

	public void nestedif() {   // Not divide by 10 is not printed y means divide by 8 is false so its skipped with 10 and exit the loop from divide by 8 itself

		int num =12;

		if(num%2==0) {

			System.out.println("Divide by 2");

			if(num%4==0) {

				System.out.println("Divide by 4");

				if(num%6==0) {

					System.out.println("Divide by 6");

					if(num%8==0) {

						System.out.println("Divide by 8");

						if(num%10==0)
						{

							System.out.println("Divide by 10");
						}
						else
						{
							System.out.println("Not Divide by 10");
						}
					}
					else
					{
						System.out.println("Not Divide by 8");
					}
				}
				else
				{
					System.out.println("Not Divide by 6");
				}
			}
			else
			{
				System.out.println("Not Divide by 4");
			}
		}
		else
		{
			System.out.println("Not Divide by 2");
		}
	}

	public void ifelseifladder() {

		if(a==1) {

			System.out.println("Yes its equal");
		}

		else if(a>10){
			System.out.println("Yes its greater than a");
		}
		else if(!(a==10)){
			System.out.println("true");
		}
		else if(a<10){
			System.out.println("Yes its lesser than a");
		}
		else if(!(a<=10)){
			System.out.println("Yes a is equal to 10");
		}
		else {
			System.out.println("Its doesn't match ");
		}


	}

	public void switchcases() {

		String proof = "Pan";

		switch(proof)
		{

		case "aadhar":{

			System.out.println(proof + "is a valid proof");
            break;
		}

		case "Pan":{

			System.out.println(proof + " is a valid proof");
            break;
		}

		case "voterr":{

			System.out.println(proof + "is a valid proof");
            break;
		}

		case "id":{

			System.out.println(proof + "is a valid proof");
            break;
		}
		
		default:{
			System.out.println("Provide a valid proof");
		}

		}

	}


	public static void main(String[] args) {

		Conditional_statement c = new Conditional_statement();
		c.cif();
		c.ifelse();
		c.nestedif();
		c.ifelseifladder();
		c.switchcases();

	}

}
