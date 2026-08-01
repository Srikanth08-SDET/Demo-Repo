package testScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeScript3 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		
		
//		FindElementS method
		
		
		ChromeDriver driver = new ChromeDriver ();
		driver.manage().window().maximize();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		Thread.sleep(3000);
		List<WebElement> allInputs = driver.findElements(By.xpath("//div[@class='form-fields']/descendant::input"));
		int count = allInputs.size();
//		System.out.println(count);
	//	string and integer pakkapakka ne vundali ante double quote lo string ichi + plus symbol ivvali like below
		System.out.println("allInputs tag Count is: " + count);
		
//		System.out.println(allInputs.size());  WE CAN WRITE LIKE THIS AS WELL INSTEAD OF STORING IN COUNT AND PRINTING COUNT WE CAN DIRECTLY PRINT allInputs from 18th line
		
		
	// List<WebElement> findElements annintini copy chesi count display chestundi but findElement only first di maatrame find out
//		chesi action perform chestadi. 
//		
//		findElement locator find out avvaka pothe NoSuchElementException vastadi. but
//		findElements locator find out kakapothe count 0 (zero) ani vastadi
		
//		List<WebElement> allInputs = driver.findElements(By.xpath("//div[@class='form-fields']/descendant::inpu"));
//		int count = allInputs.size();
//		System.out.println(count);
		
	//	locator wrong ga vundi kaabatti count zero chupistundi. instead of NoSuchElementFind Exception. because its 
//		findelements. 

	}

}
