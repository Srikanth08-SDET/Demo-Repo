package callingFromOtherPackage;

import accessModifiersExamples.ProtectedAccessModifier;

public class ProtectedWithChildClassInOtherPack extends ProtectedAccessModifier {

	public static void main(String[] args) {
		
		ProtectedWithChildClassInOtherPack PWCCIOP = new ProtectedWithChildClassInOtherPack();
		System.out.println(PWCCIOP.a);
		System.out.println(PWCCIOP.str);
		PWCCIOP.method1();	
		
		

	}

}
