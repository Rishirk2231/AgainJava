package ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHandlingDemo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter two numbers:");
		
		try 
		{
			int num1 = sc.nextInt();
			int num2 = sc.nextInt();

			System.out.println(num1/num2);
		}

//		catch(ArithmeticException e ) {
//
//			System.out.println("Arithmetic Exception handled");
//			System.err.println("Arithmetic Exception handled");
//			System.out.println(e.getMessage());
//			e.printStackTrace();
//		}
//
//		catch(InputMismatchException e ) {
//
//			System.out.println("InputMismatch Exception handled");
//			System.err.println("InputMismatch Exception handled");
//			System.out.println(e.getMessage());
//			e.printStackTrace();
//		}
		
		// If we give the parent exception in above, In below arithmetic and inputmismatch exception throw error coz parent exception itself enough then y we needed thats y its shows error if we give parent in above means
		
		catch(Exception e) {
			
			System.out.println("Unknown Exception handled");
			System.err.println("Unknown Exception handled");
			System.out.println(e.getMessage());
			e.printStackTrace();
			
		}
		
		// Whether its error or not error its compulsory execute the finally programs
		finally {
			
			System.out.println("Finally completed");
			sc.close();
		}

	}

}
