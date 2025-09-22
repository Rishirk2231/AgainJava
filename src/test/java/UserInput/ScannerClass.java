package UserInput;

import java.util.Scanner;

public class ScannerClass {

	public static void main(String[] args) {
		
		System.out.println("Enter two numbers: ");
		Scanner sc = new Scanner(System.in);

		int num1 = sc.nextInt();
		int num2 = sc.nextInt();

		// Consume leftover newline
		sc.nextLine(); 

		System.out.println("Sum: " + (num1 + num2));

		System.out.println("Enter two characters:");
		String a = sc.nextLine();
		String b = sc.nextLine();		

		System.out.println("Concatenated: " + a + b);

		System.out.println("Enter a double:");
		double d = sc.nextDouble();
		System.out.println("Double value: " + d);

	}
}
