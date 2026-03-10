package pageobjects;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class IndentPage {
private WebDriver driver;


public IndentPage(WebDriver driver) {
    this.driver = driver;
}

// Selectors
private By purchaseTypeDropdown = By.id("objPIND_TrnIndent_PurchaseTypeId");
private By processDropdown = By.id("ProcessID");
private By priorityDropdown = By.id("objPIND_TrnIndent_Priority");
private By facilityInput = By.name("FacilityText");
private By poApprovalDropdown = By.id("objPIND_TrnIndent_IsPoRequired");
private By budgetedYesRadio = By.id("BudgetTrue");
private By budgetedNoRadio = By.id("BudgetFalse");
private By currencyDropdown = By.id("objPIND_TrnIndent_CurrencyType");
private By paymentTypeDropdown = By.id("objPIND_TrnIndent.PaymentTerm");
private By remarkTextarea = By.name("objPIND_TrnIndent.CreatorRemark");
private By justificationTextarea = By.name("objPIND_TrnIndent.BudgetJustification");
private By submitButton = By.name("submit");

// Actions
public void selectPurchaseType(String type) {
    driver.findElement(purchaseTypeDropdown).sendKeys(type);
}

public void selectProcess(String process) {
    driver.findElement(processDropdown).sendKeys(process);
}

public void selectPriority(String priority) {
    driver.findElement(priorityDropdown).sendKeys(priority);
}

public void enterFacility(String facility) {
    driver.findElement(facilityInput).sendKeys(facility);
}

public void selectPoApproval(String option) {
    driver.findElement(poApprovalDropdown).sendKeys(option);
}

public void selectBudgetedStatus(boolean isBudgeted) {
    if (isBudgeted) {
        driver.findElement(budgetedYesRadio).click();
    } else {
        driver.findElement(budgetedNoRadio).click();
    }
}

public void selectCurrency(String currency) {
    driver.findElement(currencyDropdown).sendKeys(currency);
}

public void selectPaymentType(String paymentType) {
    driver.findElement(paymentTypeDropdown).sendKeys(paymentType);
}

public void enterRemark(String remark) {
    driver.findElement(remarkTextarea).sendKeys(remark);
}

public void enterJustification(String justification) {
    driver.findElement(justificationTextarea).sendKeys(justification);
}

public void submitForm() {
    driver.findElement(submitButton).click();
}


}
