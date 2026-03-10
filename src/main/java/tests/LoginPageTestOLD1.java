package tests;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjects.LoginPage;

public class LoginPageTestOLD1 {
	private WebDriver driver;
	private String baseUrl = "http://epinetuat/ProcurementIndent/Account/Login";
	private LoginPage loginPage;

	@BeforeMethod
	public void setUp() {
		// Set the path to ChromeDriver if it's not set globally
		WebDriverManager.chromedriver().setup();

		driver = new ChromeDriver();
		loginPage = new LoginPage(driver); // Constructor should be defined in LoginPage
		driver.get(baseUrl);
	}

	@AfterMethod
	public void tearDown(ITestResult result) {
		if (ITestResult.SUCCESS == result.getStatus()) {
			takeScreenshot(result.getName());
		}
		if (driver != null) {
			driver.quit();
		}
	}

	private void takeScreenshot(String testName) {
		try { // Generate unique filename with timestamp
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String dest = "D:/screenshot/" + testName + "_" + timestamp + ".png";
			FileUtils.copyFile(src, new File(dest));
			System.out.println("Screenshot saved at: " + dest);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testLoginWithEmptyFields() {
		loginPage.clickLoginButton();
		Assert.assertEquals(loginPage.getEmployeeCodeError(), "Employee code is required");
		Assert.assertEquals(loginPage.getPasswordError(), "Password is required");
	}

	@Test
	public void testLoginWithValidCredentials() throws InterruptedException {
		loginPage.enterEmployeeCode("e054805");
		loginPage.enterPassword("123");
		loginPage.clickLoginButton();
		wait(5000);

		// Example: verify successful login by URL or element
		Assert.assertTrue(driver.getCurrentUrl().contains("http://epinetuat/ProcurementIndent/Indent/IndentList"));
		
		wait(5000);
	}

	@Test
	public void testLoginWithInvalidCredentials() {
		loginPage.enterEmployeeCode("e054");
		loginPage.enterPassword("12");
		loginPage.clickLoginButton();

		// Example: verify error message
		// Assert.assertEquals(loginPage.getLoginError(), "Invalid credentials");
	}

}
