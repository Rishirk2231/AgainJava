package FibonacciSeries;

public class FibonacciSeries {

	public static void main(String[] args) {

		int n = 10; // We set n = 10 to print the first 10 Fibonacci numbers.
		
		int a = 0, b = 1; // a and b represent the first two numbers in the Fibonacci sequence.

		System.out.print("Fibonacci Series up to " + n + " terms: ");

		for (int i = 1; i <= n; i++) { // This is a for loop that runs n times (from 1 to 10).
			
			System.out.print(a + " "); //Prints the current number (a) in the sequence.

			int next = a + b;  //Calculates the next Fibonacci number by adding a + b.
			a = b;             //Now, set a to b (shift a one step forward).
			b = next;          //Set b to next (move b to the next calculated value).

		}
	}
}

