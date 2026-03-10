package pageobjects;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class Add {
    private WebDriver driver;
    
    // Input fields
    private By indentNoInput = By.xpath("//input[@readonly='readonly' and @class='form-control']");
    private By programNameInput = By.id("ProgramName");
    private By serialNoInput = By.id("SerialNo");
    private By budgetAmountInput = By.className("BudgetAmount");
    private By facilityInput = By.id("FacilityText");
    private By ratingsRemarksInput = By.id("ratingRemarks");
    
    // Dropdowns
    private By purchaseTypeDropdown = By.id("objPIND_TrnIndent_PurchaseTypeId");
    private By processDropdown = By.id("ProcessID");
    private By priorityDropdown = By.id("objPIND_TrnIndent_Priority");
    private By poApprovalDropdown = By.id("objPIND_TrnIndent_IsPoRequired");
    private By budgetFromDropdown = By.id("objPIND_TrnIndent_BudgetFrom");
    
    // Radio buttons
    private By budgetedYesRadio = By.id("BudgetTrue");
    private By budgetedNoRadio = By.id("BudgetFalse");
    
    // Buttons
    private By logoutButton = By.xpath("//button[@onclick='ShowLoading();location.href=\"/ProcurementIndent/Account/Logout\"']");
    private By submitRatingButton = By.xpath("//button[@onclick='SubmitRating()']");
    
    // Other elements
    private By userSpan = By.xpath("//span[text()='Vivek Shinde']");
    
    public Add(WebDriver driver) {
        this.driver = driver;
    }
    
    // Input field actions
    public String getIndentNo() {
        return driver.findElement(indentNoInput).getAttribute("value");
    }
    
    public void enterProgramName(String programName) {
        driver.findElement(programNameInput).clear();
        driver.findElement(programNameInput).sendKeys(programName);
    }
    
    public void enterSerialNo(String serialNo) {
        driver.findElement(serialNoInput).clear();
        driver.findElement(serialNoInput).sendKeys(serialNo);
    }
    
    public void enterBudgetAmount(String amount) {
        driver.findElement(budgetAmountInput).clear();
        driver.findElement(budgetAmountInput).sendKeys(amount);
    }
    
    public void enterFacility(String facility) {
        driver.findElement(facilityInput).clear();
        driver.findElement(facilityInput).sendKeys(facility);
    }
    
    public void enterRatingsRemarks(String remarks) {
        driver.findElement(ratingsRemarksInput).clear();
        driver.findElement(ratingsRemarksInput).sendKeys(remarks);
    }
    
    // Dropdown actions
    public void selectPurchaseType(String purchaseType) {
        Select dropdown = new Select(driver.findElement(purchaseTypeDropdown));
        dropdown.selectByVisibleText(purchaseType);
    }
    
    public void selectProcess(String process) {
        Select dropdown = new Select(driver.findElement(processDropdown));
        dropdown.selectByVisibleText(process);
    }
    
    public void selectPriority(String priority) {
        Select dropdown = new Select(driver.findElement(priorityDropdown));
        dropdown.selectByVisibleText(priority);
    }
    
    public void selectPoApprovalRequired(String option) {
        Select dropdown = new Select(driver.findElement(poApprovalDropdown));
        dropdown.selectByVisibleText(option);
    }
    
    public void selectBudgetFrom(String budgetFrom) {
        Select dropdown = new Select(driver.findElement(budgetFromDropdown));
        dropdown.selectByVisibleText(budgetFrom);
    }
    
    // Radio button actions
    public void selectBudgetedYes() {
        driver.findElement(budgetedYesRadio).click();
    }
    
    public void selectBudgetedNo() {
        driver.findElement(budgetedNoRadio).click();
    }
    
    public boolean isBudgetedYesSelected() {
        return driver.findElement(budgetedYesRadio).isSelected();
    }
    
    public boolean isBudgetedNoSelected() {
        return driver.findElement(budgetedNoRadio).isSelected();
    }
    
    // Button actions
    public void clickLogout() {
        driver.findElement(logoutButton).click();
    }
    
    public void clickSubmitRating() {
        driver.findElement(submitRatingButton).click();
    }
    
    // Other element actions
    public String getUserName() {
        return driver.findElement(userSpan).getText();
    }
    
    public boolean isUserNameDisplayed() {
        return driver.findElement(userSpan).isDisplayed();
    }
    
    // Utility methods
    public void fillIndentForm(String purchaseType, String process, String priority, 
                              String facility, String budgetAmount, boolean isBudgetedYes) {
        selectPurchaseType(purchaseType);
        selectProcess(process);
        selectPriority(priority);
        enterFacility(facility);
        enterBudgetAmount(budgetAmount);
        if (isBudgetedYes) {
            selectBudgetedYes();
        } else {
            selectBudgetedNo();
        }
    }
}