package javaPractice;

public class CallingInterFaceMethodsFromChildClass {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		Animal an = new ChildClassForInterface();
		
			//Child yokka object ni parent reference(an) lo store chestunnam 
			//
		
		an.catSound();
		an.tigerSound();
		an.hourseSound();
		
		
	}

}
