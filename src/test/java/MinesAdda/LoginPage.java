package MinesAdda;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://www.minesadda.com/");
		Thread.sleep(10000);
		WebElement popup = driver.findElement(By.xpath("//button[contains(@class,'rounded-full') and contains(@class,'bg-black')]"));
		popup.click();
		Thread.sleep(3000);
		driver.close();
		
		
	}

}
