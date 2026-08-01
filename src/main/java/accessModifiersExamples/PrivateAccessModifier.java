package accessModifiersExamples;

public class PrivateAccessModifier {

	private int a = 10;
	
	private void method1() {
		System.out.println("Hello World");
	}
	

//	WE ARE JUST CALLING PRIVATE INT AND
//	WE ARE JUST CALLING PRIVATE METHOD 
	//with in the class lo inko calss yokka variables in call cheyyali ante aa class name tho intance create cheyyali
	//like below
//	 USING MAIN METHOD TO EXECUTE
	
	public static void main (String[] args) {
		
		PrivateAccessModifier PAM = new PrivateAccessModifier();
		
		System.out.println(PAM.a);
		PAM.method1();
			
		
		}
				

		}

		
	// EVEN IF WE CALL ABOVE RPIVATE VARIABLES AND METHODS in out side of the class it willnot 

	class CallingOutSideOfTheClass {
		
		public static void man(String[] args) {
			
			
//			PrivateAccessModifier PAM1 = PrivateAccessModifier();
			
//			HERE We DON'T SEE THE VARIABLES AND METHODS WHICH WE CREATED IN PRIVATE
			
		}
		
		
		
	}
		

