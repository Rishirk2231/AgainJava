package InterfaceDemo;

public class Son implements Father{
	
	public void sonbike() {
		
		System.out.println("Son bike");
		
	}
	
	@Override
	public void fathercar() {
		
		System.out.println("Father car1");
		
	}
	
	public static void main(String[] args) {
		
		Son s = new Son();
		s.sonbike();
		s.fathercar();
		System.out.println(s.any);
		
		//s.any=6000; --> It shows error coz it final field u can use but cant able to change the variable values from father 
		//Father f = new Father(); --> We can't create the object coz it contains abstract class 
		
	}
}
