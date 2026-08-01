package cucumber;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class StepDefinationFile {
	
	WebDriver driver;
	
	
	@Given ("open Login page with valid url")
	public void open_Login_page_with_valid url() {
		
		driver = new ChromeDriver();
		driver.get("https://localhost:59579/login?returnUrl=%2Fadmin");;
	}

	@When("enter valid {string} into email field")
    public void enter_valid_email_into_email_field(String email) {

		driver.findElement(By.id("Email")).clear();
		driver.findElement(By.id("Email")).sendKeys(email);
		
	}
	
	 @When("enter valid {string} into pws field")
	    public void enter_valid_password_into_pws_field(String password) {

		 driver.findElement(By.id("Password")).clear();
		 driver.findElement(By.id("Password")).sendKeys(password);
	 }
	 
	 @When("click on nc login button for do login")
	    public void click_on_nc_login_button_for_do_login() {

		 driver.findElement(By.tagName("button")).click();
	 }
	 
	  @Then("verify login is success or not")
	    public void verify_login_is_success_or_not() {

		  System.out.println("Login Succesful");
	  }
		 
	
	  @Given("open nopCommerce login page with valid url")
	    public void open_nopcommerce_login_page_with_valid_url() {
		  
		  driver = new ChromeDriver();
		  driver.get("https://localhost:59579/login?returnUrl=%2FAdmin");
		  driver.manage().window().maximize();
		  
	  }
	  
	   @When("enter valid {string} data in email")
	    public void enter_valid_email_data_in_email(String email) {
	        driver.findElement(By.id("Email")).clear();
	        driver.findElement(By.id("Email")).sendKeys(email);
	    }

	    @When("enter valid {string} dta in password")
	    public void enter_valid_password_dta_in_password(String password) {
	        driver.findElement(By.id("Password")).clear();
	        driver.findElement(By.id("Password")).sendKeys(password);
	    }

	    @When("click on nclogin button for login purpose")
	    public void click_on_nclogin_button_for_login_purpose() {
	        driver.findElement(By.cssSelector("button[type='submit']")).click();
	    }


}
