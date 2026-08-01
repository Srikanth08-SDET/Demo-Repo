package testNGExamples;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


//@Listeners(testNGExamples.TestExample14.class)  // AS WE ARE CONVERTING INTO SUITE FILE ADN RUNNING FROM THERE REMOVING THIS ANNOTATION. 
			// AND IN SUITE FILE .class ANI ADD CHEYYAKUDADU..... NO NEED TO ADD .class word

public class TestExample13 {

	WebDriver driver;

	@Test
	public void faceBook() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		driver.quit();
	}

	@Test
	public void googleApp() {
		Assert.fail();     //Wantedly we are fialing this method
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		driver.quit();
	}

	@Test(dependsOnMethods = "googleApp")    //We are mentioining this as depends on "googleApp" SO this method will come in Skipped status
	public void linkedIN() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.linkedin.com");
		driver.quit();
	}

}
