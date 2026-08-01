package NCTestScript;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ncPages.CommonUtility;
import ncPages.NC_DashboardPage;
import ncPages.NC_LoginPage;
import ncPages.NC_ProductPage;

public class NC_ProductSearchTS {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

//		ChromeDriver lo vunna methods ni use chesukovali ante we careated a Objce no
//		so then only we can use aa class lo vunna methods ni call/use cheyyachu
//		
//		nenu alaredy classes create chesanu kadaa... dantlo vunna methods ni call chesukovali ante even I need to create a objcet na.. so creating the object below

		CommonUtility common = new CommonUtility();

		NC_DashboardPage ndp = new NC_DashboardPage();
		NC_LoginPage nlp = new NC_LoginPage();
		NC_ProductPage npp = new NC_ProductPage();

		common.openNCLoginPage();
		common.maximizeBrowser();
		common.addSynch();

		nlp.enterEmail();
		nlp.enterPassword();
		nlp.clickOnLoginBtn();

		if (ndp.verfiyDashboard()) {

			common.clickOnCatalog();
			common.clickOnProducts();
			npp.enterProductName();
			npp.clickOnProductSearchBtn();

		}

		else {

			System.out.println("Login not success");

		}

		common.clickOnLogout();
		common.tearDown();

	}

}
