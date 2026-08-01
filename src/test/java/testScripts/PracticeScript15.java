package testScripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeScript15 {

	public static void main(String[] args) throws Exception {

		
		
//		Waiting methods ();
				
				WebDriver driver = new ChromeDriver();
				
				driver.manage().window().maximize();
				
				driver.get("https://admin-demo.nopcommerce.com/login?returnUrl=%2Fadmin%2F");
				
//				Thread.sleep(3000);
				
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
				wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.tagName("button"))));
				
				driver.findElement(By.tagName("button")).click();
				
//				Thread.sleep(3000);
				
				WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
				wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//p[contains(text(),'Catalog')][1]"))));
				
				
				driver.findElement(By.xpath("//p[contains(text(),'Catalog')][1]")).click();
				
				Thread.sleep(3000);
				
				driver.findElement(By.xpath("//p[contains(text(),'Products')][1]")).click();
				
				Thread.sleep(3000);
				
				List<WebElement> rowCount = driver.findElements(By.xpath("//table[@id='products-grid']/tbody/tr"));
				
				int rows = rowCount.size();
				
				System.out.println("Total Rows Count :" +rows);
				
				Thread.sleep(3000);
				
				List<WebElement> cellCount = driver.findElements(By.xpath("//table[@id='products-grid']/tbody/tr[1]/td"));
				
				int cells = cellCount.size();
				
				System.out.println("Total Cell Counts :" + cells);
				
				Thread.sleep(3000);
				
				for (int r = 1; r <= rows; r++) {
					
					for (int c = 1; c <= cells; c++) {
						
						 WebElement captureTable = driver.findElement(By.xpath("//table[@id='products-grid']/tbody/tr["+r+"]/td["+c+"]"));
						 String printTable = captureTable.getText();
						
						System.out.print(printTable);
						 
					}
						System.out.println();
							 		 			
				}
				
				driver.quit();
					
				
			}

	
}
