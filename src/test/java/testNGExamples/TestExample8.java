package testNGExamples;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;


//ABOUT HARD ASSERTION

public class TestExample8 {
	
	@Test
	public void method1() {
	
	int a = 10;
	int b = 10;
	
	//INSTEAD OF BELOW 5 LINES COCDE WE CAN USE ASSERTIONS
	
	Assert.assertEquals(a == b, false, "Both are not same"); //IKKADA assertEquals icham kaabatti kina vunna two lins kuda execute avvavu, "Both are not same" ane messagedisplay avutundi
	
	//HARD ASSERTION ANTAMU
	
	//IF WE GIVE assertNotEquals isthe KINDA RENDU LINES PRINT AVUTUNDI BUT error message display avvadu.
	
	System.out.println("Hellow World");
	System.out.println("Hi Nanee");
	
	
//	if(a==b) {
//		System.out.println("Both are same");
//		
//	}	
//	
//	else {
//		System.out.println("Both are different values");
//	}
	
}
	
}
