package AgainJava;

public class String_Demo {


	public void firststring() {

		String s = "Rishi kumar";

		System.out.println(s);

		System.out.println(s + " Rk");

		System.out.println(s);

		System.out.println(s.replace('i', 'K'));

		System.out.println(s);

		System.out.println(s.hashCode());

		String s1 = "Oranium";   // If we give same name in s and s1 it will display same hashcode numbers

		System.out.println(s1.hashCode());  // Returns the memory address of the string

	}

	public void secondstring() {

		String s = "Rishi";

		String s2 = "Rishi";

		String s1 = new String("Rishi");	

		String s3 = "Kumar";

		System.out.println(s.equals(s1));  //True

		System.out.println(s==s1);   // False

		System.out.println(s==s2);   //True

		System.out.println(s1==s2);  //False

		System.out.println(s==s3);   //False
		;

		//( Equals -> Its compared content in the string) (== -> Its address comparing)    
		//  Equals is method and == is comparing
	}

	public void thirdstring() {


		String s = "Rishi kumar";

		String s1 = "    Welcome Guys   ";

		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());

		System.out.println(s);
		System.out.println(s1);
		System.out.println(s1.trim());  // It removes spaces in front and back

		System.out.println(s.indexOf('k'));  //6

		System.out.println(s.lastIndexOf('i'));  //4

		System.out.println(s1.charAt(5));   //e

		System.out.println(s1.startsWith(" "));  //true

		System.out.println(s.endsWith("r"));  //true

		System.out.println(s1.contains("elc"));  //true

		System.out.println(s.concat(s1));  //Rishi kumar    Welcome Guys 

		// Cut down the string

		System.out.println(s1.substring(5));    //elcome Guys 

		System.out.println(s1.substring(5, 14));  //elcome Gu

		System.out.println();
		System.out.println("CharArray");

		//Char array

		char[] c = s.toCharArray();

		for(char char1 : c) {

			System.out.println(char1);  // O/P will be line by line

		}

		System.out.println();
		System.out.println("Split function");


		//split

		String s2 = "Rishi kumar";

		String[] s4 = s2.split(" ");

		for(String str : s4)
		{
			//char[] charArray = str.toCharArray();
			//System.out.println(charArray);
			System.out.println(str);     // Rishikumar split in Rishi in one line and kumar in one line
		}

		System.out.println();

		System.out.println("Reverse String");

		//Reverse string

		String s5 = "Rishi kumar";

		String revstr = "";

		for(int i=s5.length()-1; i>=0; i--) {

			revstr = revstr + s5.charAt(i);
		}
		System.out.println(revstr);
		System.out.println();

		System.out.println("Another method of reverse string");

		String s6 = "Rishi kumar";		

		for(int i=s6.length()-1; i>=0; i--) {

			System.out.print(s6.charAt(i));
		}


		System.out.println(s2.length());   // 11 not by index its by characters

	}

	public void fourthstring() {
		
		StringBuffer sb = new StringBuffer("Welcome ");

		sb.append("guys");  //Welcome guys
		
		System.out.println(sb);
		
		sb.insert(2, 't');    //Wetlcome guys
		
		System.out.println(sb);
		
		sb.replace(2, 5, "aaa");  //Weaaaome guys
		
		System.out.println(sb);
		
		sb.reverse();
		
		System.out.println(sb);  // syug emoclteW
		
		sb.deleteCharAt(1);
		
		System.out.println(sb);    //sug emoclteW
		
		System.out.println(sb.hashCode());

	}

	public static void main(String[] args) {

		String_Demo s = new String_Demo();
		s.firststring();
		s.secondstring();
		s.thirdstring();
		s.fourthstring();


	}

}
