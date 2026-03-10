package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Proc {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Login

		driver.get("http://epinetuat/ProcurementIndent/Account/Login");

		driver.findElement(By.id("employee_code")).sendKeys("e054805");
		driver.findElement(By.id("password")).sendKeys("123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

		// Add Indent

		driver.findElement(By.xpath("//a[normalize-space()='Create Indent']")).click();

		//purchase type
		WebElement PurchaseType = driver.findElement(By.xpath("//select[@name='objPIND_TrnIndent.PurchaseTypeId']"));
		Select selectPurchaseType = new Select (PurchaseType);
		selectPurchaseType.selectByVisibleText("Fixed Asset");
	
		//priority
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//select[@name='objPIND_TrnIndent.Priority']/option[text()='High']")));

		WebElement Priority = driver.findElement(By.xpath("//select[@name='objPIND_TrnIndent.Priority']"));
		Select selectPriority = new Select(Priority);
		selectPriority.selectByVisibleText("High");
		
		//Facility
		WebElement inputBox = driver.findElement(By.xpath("//input[@name='FacilityText']")); 
		inputBox.sendKeys("Salasar Business Park"); // Wait for suggestion and click it 
		inputBox.sendKeys(Keys.ARROW_DOWN);
		//inputBox.sendKeys(Keys.ENTER);
		inputBox.sendKeys(Keys.TAB);
	
		
		//Bill to Process
		
		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']")); 
		for (WebElement checkbox : checkboxes) 
		{ if (!checkbox.isSelected()) 
		{ checkbox.click(); 
		} 
		}
			
			
		}
	}

