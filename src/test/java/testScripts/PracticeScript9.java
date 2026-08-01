package testScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PracticeScript9 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		
		
//		SELECT CLASS
		
				
		ChromeDriver driver = new ChromeDriver ();
		driver.manage().window().maximize();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		Thread.sleep(3000);
		
		driver.findElement(By.tagName("button")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Catalog')][1]")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Products')][1]")).click();
		
		Thread.sleep(3000);
		
		WebElement catagory = driver.findElement(By.id("SearchCategoryId"));
		
//		WebElement ni import chesukunnam
//		And category ane vaadu balaheenudu kaabatti select class ichi select class lo pass chestunnam. so that catagory can use all methods of Select class
		
		Select selection = new Select(catagory);
		
//		Select Class ni import chesukovali
//		catalog ni argument la  pass cheyyadaaniki double quotes ivvakudadu only single quotes ye ivvali.
		
		selection.selectByVisibleText("Books");
		
		Thread.sleep(2000);
		
		selection.selectByIndex(5);
		
		Thread.sleep(2000);
		
		selection.selectByValue("9");
		
		List<WebElement> allOption = selection.getOptions();
		
//		getOptions return type and findElements return type is same List<WebElement>. 
//		BUT .getOptions is from Select CLASS
//		findElement is from SearchContext(); INTERFACE
		
//		List ni import chesukovali
		
		int count = allOption.size();
	
		System.out.println(count);

//		ILA KUDA RAASUKOVACHU

//		System.out.println(allOption.size());  ----- WITHOUT STORING SIZE IN COUNT INTEGER.
		
		//		DISPLAYING ALL ELEMENTS TEXT FROM DROPDOWN IN CONSOLE by using simple FOR EACH LOOP
		
		for (WebElement oneElement:allOption) {
				String elementName = oneElement.getText();
				System.out.println(elementName);
			
			
		}
		
		
		driver.quit();
		
	}

}
