package constructorExample;

public class Example2 {

	public static void main(String[] args) {

		// Example1 lo vunna instance call cheyyali ante Object create chesukovali
		// (Instance create cheyyali).

//		example1 anedi different class kabatti constructor create chesetappudu ADD ARGUMENT TO MATCH EXAMPLE1 ani chupistadi so that we can add

		// BELOW USING CONSTRUCTOR METHOD
//		Example1 ex1 = new Example1(101, "Sreelu", 9848022338L);
//		
//		System.out.println(ex1.a);
//		System.out.println(ex1.str);
//		System.out.println(ex1.l);

		// WTIH OUT USING CONSTRUCTOR METHOD IT WILL NOT ASSIGN ANY VALUES JUST ASSIGN
		// DUPLICATE OR DEFAULT VALUES ONLY
		//BUT AA CONSTRUCTOR NI KUDA COMMENT CHEYYALI... CONSTRUCTOR CREATE AIE VUNDAKOODADU KADA SO...
		//SO EXAMPLE1 LO VUNNA CONSTRUCTOR NI COMMENT CHESAM SO THAT WE CAN EXECUTE THE BELOW CODE
		//ADD ARGUEMTNS TO MATCH Exmaple! ani vastadi if we don't comment constructor method

		Example1 ex1 = new Example1();

		System.out.println(ex1.a);
		System.out.println(ex1.str);
		System.out.println(ex1.l);

	}

}
