package tests;

//import base.BaseTest1;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.LoginPage;
import pageobjects.AddIndentPage;

public class test1 extends BaseTest1 {

	@Test
	public void testAddIndentForm() {
		// Step 1: Login
		LoginPage loginPage = new LoginPage(driver);
		loginPage.loginValidUser("admin", "admin123"); // 🔹 update creds

		// Step 2: Navigate to Add Indent page
		driver.get("http://your-app-url/addIndent"); // 🔹 replace with actual Add Indent URL

		// Step 3: Fill form
		AddIndentPage indentPage = new AddIndentPage(driver);
		indentPage.fillMandatoryFields("IND001", "2025-09-29", "Fixed Asset", "Project A");
		indentPage.clickSubmit();

		// Step 4: Verify success
		// 🔹 Change locator/validation according to success message
		Assert.assertTrue(driver.getPageSource().contains("Indent saved successfully"), "Indent not saved!");
	}
}
