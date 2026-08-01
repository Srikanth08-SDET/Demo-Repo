package testNGExamples;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestExample10 {

	
	//PARAMETER EXAMPLE
	
	@Parameters({"email", "password"})
	@Test
	public void ncLogin(String un, String pws) {
		
		System.out.println("UN Data Came From Suite File "+ un);
		System.out.println("PWS Data Came From Suite File "+ pws);
		
		
	}
}
