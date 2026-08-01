package callingFromOtherPackage;

import accessModifiersExamples.AccessExample1;

public class CallingFromOtherPack {

	public static void main(String[] args) {

		AccessExample1 ae = new AccessExample1();
		
		System.out.println(ae.a);
		System.out.println(ae.str);
		
		ae.method1();
		
		
//		IF WE ARE TRYING AccessExample2 from this package it will not be cause that was created as default means that will be called with in package only.
		
//		AccessExample2 ae2 = new AccessExample2();    // SEE WE ARE NOT EVEN SEEING IMPORT STATEMENT OR THAT CLASS.
		
	}

}
