package withOutFrameWork;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tricentis {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
				
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//a[contains(text(),'Log in')]")).click();
		driver.findElement(By.id("Email")).click();
		driver.findElement(By.id("Email")).sendKeys("ashwineesrikanth@gmail.com");
		driver.findElement(By.id("Password")).click();
		driver.findElement(By.id("Password")).sendKeys("Sri@tosca1");
		driver.findElement(By.xpath("//input[@class='button-1 login-button' and @value='Log in']")).click();
		Thread.sleep(4000);
		
		if(driver.findElement(By.xpath("//a[contains(text(),'gmail.')]")).isDisplayed()) {
			driver.findElement(By.linkText("Computers")).click();
			driver.findElement((By.xpath("(//a[contains(text(),'Desktop')])[3]"))).click();
			Thread.sleep(3000);
		
			if(driver.findElement(By.xpath("//h1[contains(text(),'Desktops')]")).isDisplayed()) {
				
				driver.findElement(By.xpath("//input[@type='button' and @value='Add to cart' and contains(@onclick,\"/addproducttocart/catalog/72/1/1\")]")).click();
				driver.findElement(By.linkText("Log out")).click();
				Thread.sleep(4000);
			}
			
		}
		
		else {
			System.out.println("Log in was not successful");
		}
		
		
		Thread.sleep(4000);
		driver.quit();
	}

}
