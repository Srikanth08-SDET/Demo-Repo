package accessModifiersExamples;

//public static void main(String[] args) {

public class ProtectedAccessModifier {
	
	protected void method1() {
		System.out.println("Hello");
	}

	protected int a = 10;
	protected String str = "SDET";
	
}

class OutsideOfTheclass {
	
	public static void main(String[] args) {
		
		ProtectedAccessModifier PAM = new ProtectedAccessModifier();
		System.out.println(PAM.a);
		
		PAM.method1();

	}

}

//}