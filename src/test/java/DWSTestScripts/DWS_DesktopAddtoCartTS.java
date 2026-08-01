package DWSTestScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import dwsPages.DWS_CommonUtilities;
import dwsPages.DWS_DesktopPage;
import dwsPages.DWS_LoginPage;
import dwsPages.DWS_UserLoggedInPage;

public class DWS_DesktopAddtoCartTS {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		
		DWS_CommonUtilities common = new DWS_CommonUtilities(driver);
		DWS_DesktopPage dsktop = new DWS_DesktopPage(driver);
		DWS_LoginPage lnp = new DWS_LoginPage(driver);
		DWS_UserLoggedInPage usremail = new DWS_UserLoggedInPage(driver);
		
		
		common.openDWSPage();
		common.browserMaximize();
		common.addSynch();
		
		lnp.clickOnLoginLin();
		lnp.enterEmail();
		lnp.enterPassWord();
		lnp.clickOnLoginBtn();
		
		if(usremail.verifyUserEmail()) {
			
			common.clickOnComputers();
			dsktop.clickOnDesktops();
			Thread.sleep(2000);
			dsktop.clickOnAddToCart();
			Thread.sleep(3000);
		}
		
		else {
			
			System.out.println("User Logged In Failed");
		}
		
		common.clickOnLogOut();
		common.tearDown();
	}
	
	

}
