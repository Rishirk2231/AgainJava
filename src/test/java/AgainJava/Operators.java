package AgainJava;

public class Operators {

	//Arithmetic operations

	int a = 10, b =20;

	public void arithmetic() {

		System.out.println("This is arithmetic");
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		System.out.println();

	}

	public void relational() {

		System.out.println("This is relational");
		System.out.println(a<b);
		System.out.println(a>b);
		System.out.println(a<=b);
		System.out.println(a>=b);
		System.out.println(a!=b);
		System.out.println(a==b);
		System.out.println();

	}

	public void logical() {

		//AND Operator   ---> If both condition is true then only it will return true or else return false when one condition is false
		System.out.println("This is AND logical");
		System.out.println(a<b && a>b);    //false
		System.out.println(a>=b && a<=b);  //false
		System.out.println(a<b && a!=b);   //true
		System.out.println(a==b && a==b);  //false
		System.out.println();

		System.out.println("This is OR logical");   // If one condition is true then its true if both condition is false then false
		System.out.println(a<b || a>b);    //true
		System.out.println(a>=b || a<=b);  //true
		System.out.println(a>b || a==b);   //false
		System.out.println(a==b || a!=b);  //true
		System.out.println();

		System.out.println("This is NOT logical");  // If condition is true if i give not (!) symbol it will change to false with that NOT symbol
		System.out.println(!(a<b)); // false
		System.out.println(!(a>b)); //true
		System.out.println(!(a<b) || (a==b)); //false
		System.out.println();

	}

	public void conditional() {

		// condition? "Statement 1" : "Statement 2" Statement 1 is true and statement 2 is false

		System.out.println("This is conditional operator");
		System.out.println((a<=b)? "A is equal to B" : "A is not equal to B");
		System.out.println();

	}

	public void shorthand() {

		System.out.println("This is shorthand operator");
		System.out.println(a+=b);
		System.out.println(a-=b);
		System.out.println(a*=b);
		System.out.println(a/=b);
		System.out.println(a%=b);
		b=a+b;
		System.out.println(b);
		System.out.println();


	}

	public void incdec() {

		System.out.println("This is incdec operator");
		System.out.println(a++);  //10++
		System.out.println(a);    //11
		System.out.println(++a);  //12
		System.out.println(a--);  //12
		System.out.println(a);    //11
		System.out.println(--a);  //10
		System.out.println(a);    //10
		System.out.println();

	}
	
	public void assignment_operator() {
		
		// = right side will assigned to left a = a+b
		// == compare right and left both sides a==b
		
	}
	
	public void concat() {
		
		System.out.println("A value is: " + a + " and B value is: " + b);
		
	}

	public static void main(String[] args) {

		Operators o = new Operators();
		o.arithmetic();
		o.relational();
		o.logical();
		o.conditional();
		o.shorthand();
		o.incdec();
		o.concat();

	}

}
