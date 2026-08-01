package testNGExamples;

import org.testng.annotations.Test;

public class TestExample12 {

	@Test(dataProvider = "NCLoginTestData", dataProviderClass = TestExample11.class)

	public void ncLogin2 (String email, String pws) {

		System.out.println("email");
		System.out.println("pws");

	}

}
