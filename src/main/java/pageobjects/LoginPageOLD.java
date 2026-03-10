package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageOLD {
private WebDriver driver;


// Selectors
private By employeeCodeField = By.id("employee_code");
private By passwordField = By.id("password");
private By loginButton = By.cssSelector(".login100-form-btn");
private By employeeCodeError = By.id("spanEmployee_code");
private By passwordError = By.id("spanPassword");

public LoginPage(WebDriver driver) {
    this.driver = driver;
}

public void enterEmployeeCode(String employeeCode) {
    driver.findElement(employeeCodeField).clear();
    driver.findElement(employeeCodeField).sendKeys(employeeCode);
}

public void enterPassword(String password) {
    driver.findElement(passwordField).clear();
    driver.findElement(passwordField).sendKeys(password);
}

public void clickLoginButton() {
    driver.findElement(loginButton).click();
}

public String getEmployeeCodeError() {
    return driver.findElement(employeeCodeError).getText();
}

public String getPasswordError() {
    return driver.findElement(passwordError).getText();
}


}
