package testNGExamples;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestExample9 {

	@Test
	public void method1() {
		
		int a = 10;
		int b = 20;
		
		// USING SOFT ASSERTION, EVEN IF IT IS FAILED IT WILL ALLOW REMIANING CODE TO EXECUTE
		// TO USE SOFT ASSERT NEED TO USE SoftAssert Class
		//TO CALL METHODS NEED TO CREATE OBJECT
		
		SoftAssert soft = new SoftAssert ();
		soft.assertEquals(a == b, false, "Both are not same");
		
		System.out.println("Hello World");
		System.out.println("Bubye World");
		
		soft.assertAll();
		
	}
	
}
