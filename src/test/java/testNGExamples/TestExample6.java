package testNGExamples;

import org.testng.annotations.Test;

public class TestExample6 {
	
	// TO CHECH THE ORDER HOW IT IS EXECUTING ANI....
	
	@Test(priority =  2)
	public void login() {
		System.out.println("Method1");
	}

	@Test(priority = 3)
	public void dashBoard() {
		
		System.out.println("Method2");
	}

	@Test(priority = 4)
	public void catalog() {
		
		System.out.println("Method3");
	}
	

}
