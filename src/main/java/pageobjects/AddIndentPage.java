package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AddIndentPage {
    private WebDriver driver;

    // Locators (from your HTML)
    private By indentNo = By.id("txtIndentNo");
    private By indentDate = By.id("txtIndentDate");
    private By purchaseTypeDropdown = By.id("ddlPurchaseType");
    private By projectDropdown = By.id("ddlProject");
    private By submitBtn = By.id("btnSubmit");

    // Constructor
    public AddIndentPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void enterIndentNo(String indentNumber) {
        driver.findElement(indentNo).sendKeys(indentNumber);
    }

    public void enterIndentDate(String date) {
        driver.findElement(indentDate).sendKeys(date);
    }

    public void selectPurchaseType(String type) {
        new Select(driver.findElement(purchaseTypeDropdown)).selectByVisibleText(type);
    }

    public void selectProject(String project) {
        new Select(driver.findElement(projectDropdown)).selectByVisibleText(project);
    }

    public void clickSubmit() {
        driver.findElement(submitBtn).click();
    }

    public void fillMandatoryFields(String indentNumber, String date, String type, String project) {
        enterIndentNo(indentNumber);
        enterIndentDate(date);
        selectPurchaseType(type);
        selectProject(project);
    }
}
