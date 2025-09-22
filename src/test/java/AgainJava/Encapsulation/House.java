package AgainJava.Encapsulation;

public class House {
	
	public static void main(String[] args) {
		
		FrndHouse f = new FrndHouse();
//		System.out.println(f.frndamount);  // Get
//		
//		f.frndamount = 2000;    // Set
//		
//		System.out.println(f.frndamount);
		
		//Get
		
		int frndamount = f.getFrndamount();
		System.out.println(frndamount);
		
		//Set
		
		f.setFrndamount(3000);
		int frndamount2 = f.getFrndamount();
		System.out.println(frndamount2);
		

	}
}
