package tests;

//import base.BaseTest1;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.LoginPage;

public class AddIndentTest extends BaseTest1 {

    @Test
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginValidUser("admin", "admin123"); // 🔹 replace with valid creds

        // Validation (replace with actual condition after login)
        String expectedUrl = "http://your-app-url/home"; 
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "Login failed!");
    }
}
