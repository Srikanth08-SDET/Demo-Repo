package testNGExamples;

import org.testng.annotations.Test;

public class TestExample7 {

	@Test(invocationCount = 10, invocationTimeOut = 100)  //WITH OUT LOOP 10 TIMES RUN AVUTUNDI EE METHOD AND WITH IN TIME FRAME LO milli seconds lo icham
	public void testMethod() {
		
		System.out.println("IT Industry");
	}
	
}
