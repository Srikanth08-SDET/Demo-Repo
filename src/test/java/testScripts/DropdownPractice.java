package testScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPractice {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		
//		PRACTICEING DROPDOWN

		
		WebDriver driver = new ChromeDriver ();
		driver.manage().window().maximize();
		
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		Thread.sleep(3000);
		
		driver.findElement(By.tagName("button")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Catalog')][1]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Products')][1]")).click();
		
		WebElement cateDropdwn = driver.findElement(By.id("SearchCategoryId"));
		
//		NOW USING SELECT CLASS AND GIVING cateDropdwn as a argument in Select calss as its a week and can't perform actions on dropdwon
		
		Select allOption = new Select(cateDropdwn);
		
//		NOW WE CAN ALL THE METHODS OF SELECT CLASS AND CAN APPLY ON cateDropdwn to select what ever the option you want
		
		allOption.selectByVisibleText("Books");
		
		Thread.sleep(2000);
		
		
//		TO DISPLAY THE SLECTED ITEM/ELEMENT IN DROPDOWN
		String selectedElement = allOption.getFirstSelectedOption().getText();
		
		System.out.println("Selected Item in DropDown :" +selectedElement);
		
		allOption.selectByIndex(5);
		
		Thread.sleep(2000);
		
		allOption.selectByValue("9");
		
		
		List<WebElement> capturAllOption = allOption.getOptions();
		
		int displyAllOption = capturAllOption.size();
		
		System.out.println("Total Elements in DropDown :" +displyAllOption);
		
		
		for ( WebElement capturOneOption : capturAllOption)	{
			
				String optionNames = capturOneOption.getText();
			
				System.out.println(optionNames);
		}
		
		driver.quit();
		
		
		
		
		
		
		
	}

}
