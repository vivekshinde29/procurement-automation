package tests;



import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjects.LoginPage;
import pageobjects.IndentPage;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;

public class IndentPageTest {
private WebDriver driver;
private LoginPage loginPage;
private IndentPage indentPage;
private String baseUrl = "http://epinetuat/ProcurementIndent/Account/Login";


@BeforeClass
public void setUp() {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get(baseUrl);
    loginPage = new LoginPage(driver);
    indentPage = new IndentPage(driver);
}

@Test(priority = 1)
public void loginWithValidCredentials() throws InterruptedException {
    loginPage.enterEmployeeCode("e054805");
    loginPage.enterPassword("123");
    loginPage.clickLoginButton();
    wait(5000);

   
    Assert.assertTrue(driver.getCurrentUrl().contains("Dashboard"), "Login failed!");
}

@Test(priority = 2, dependsOnMethods = {"loginWithValidCredentials"})
public void addNewIndentForm() throws InterruptedException {
	wait(5000);
    driver.get("http://epinetuat/ProcurementIndent/Indent/AddIndent");

    indentPage.selectPurchaseType("Fixed Asset");
    indentPage.selectProcess("Facilities");
    indentPage.selectPriority("High");
    indentPage.enterFacility("Main Facility");
    indentPage.selectPoApproval("PO");
    indentPage.selectBudgetedStatus(true);
    indentPage.selectCurrency("INR - ₹");
    indentPage.selectPaymentType("Credit Card");
    indentPage.enterRemark("This is a test remark.");
    indentPage.enterJustification("This is a test justification.");

    indentPage.submitForm();

   
    Assert.assertTrue(driver.getPageSource().contains("Indent submitted successfully"),
            "Indent form submission failed!");
}


@AfterMethod
public void captureScreenshotOnFailure(ITestResult result) {
    if (ITestResult.FAILURE == result.getStatus()) {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filePath = "D:/screenshot/" + result.getName() + "_" + timestamp + ".png";
        try {
            FileUtils.copyFile(srcFile, new File(filePath));
            System.out.println("📸 Screenshot saved at: " + filePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

@AfterClass
public void tearDown() {
    driver.quit();
}


}
