package javaPractice;

public class PracticeStaticClass {

	int a = 10;
	static int b = 20;
		
	
	public static void main(String[] args) {

		PracticeStaticClass ver = new PracticeStaticClass();
		
		System.out.println(ver.a); 
		
		System.out.println(a);
		
		System.out.println(b);   // we can call like this and like below as well as its a static variable
				
		System.out.println(PracticeStaticClass.b);
		
		
	}

}
