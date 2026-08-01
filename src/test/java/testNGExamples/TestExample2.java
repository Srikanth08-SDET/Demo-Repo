package testNGExamples;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestExample2 {

	//veeti oder yela vunna kuda ivi orderlone execute avutaie	
	
	
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("This is a BeforeSuite Method");
	}

	
	@BeforeClass
	public void beforeClass() {
		System.out.println("This is a BeforeClass Method");
	}
	
	@BeforeTest
	public void beforeTest() {
		System.out.println("This is a BeforeTest Method");
	}

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("This is a BeforeMethod Method");
	}

	//method1 and method2 vunnaie kaabatti @BeforeMethod @AfterMethod two times execute avutaie
	//yenni methoda vunte anni saarlu execute avutaie 
	
	@Test(groups = "Smoke")
	public void testMethod1() {

		System.out.println("This is a Test Method1");
	}
	
	@Test(groups = "Regression")
	public void testMethod2() {

		System.out.println("This is a Test Method2");
	}
	
	@AfterMethod
	public void afterMethod() {

		System.out.println("This is a AfterMethod method");
	}

	@AfterClass
	public void afterClass() {

		System.out.println("This is a AfterClass method");
	}

	@AfterTest
	public void afterTest() {

		System.out.println("This is a AfterTest method");
	}
		
	@AfterSuite
	public void afterSuite() {
		
		System.out.println("This is a AfterSuite method");
	}
	
	
}
