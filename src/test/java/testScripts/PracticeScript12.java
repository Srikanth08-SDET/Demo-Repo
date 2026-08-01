package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PracticeScript12 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		
		
		
		WebDriver driver = new ChromeDriver ();
		
		Actions action = new Actions (driver);
		
		driver.manage().window().maximize();
		
		driver.get("https://jqueryui.com/droppable/");
		
		Thread.sleep(15000);
		
		driver.switchTo().frame(0);
		
//		TO FIND THE ELEMENTS WHICH ARE IN ANOTHER DOCUMENT (FRAME) INSIDE THE MAIN DOCUMENT SO USED SWITCHTO (); 
		
				
		WebElement srcFile = driver.findElement(By.xpath("//p[contains(text(), 'Drag')]"));
		WebElement trgFile = driver.findElement(By.id("droppable"));
		
		Thread.sleep(3000);
		
		action.dragAndDrop(srcFile, trgFile).perform();

//		TO COME OUT THE FRAME TO MAIN DOCUMENT USING BELOW METHOD TO PERFOMR QUIT ACTION OR ANY ANOTHER METHODS IN MAIN DOCUMENT
		
		driver.switchTo().defaultContent();
		
		Thread.sleep(3000);
		
		driver.quit();

	}

}
