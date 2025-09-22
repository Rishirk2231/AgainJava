package MultipleInheritance;

public class Son implements Grandfather, Father{
	
	public void benz() {
		
		System.out.println("Son car");
	}

	@Override
	public void hyundai() {
		System.out.println("Father car");
		
	}

	@Override
	public void ambassador() {
		System.out.println("Grandfather car");
		
	}
	
	public static void main(String[] args) {
		Son s = new Son();
		s.benz();
		s.hyundai();
		s.ambassador();
		
	}

}
