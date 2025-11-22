package orangehrm;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.StaleElementReferenceException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class UpdateEmployee extends BaseTest {
  
	@Test
	public void Update()
	{

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		String empId = "0016";
		String newMiddleName = "abcd";
		String employeeName = "Naveen";
		// ------------------------------------------------
		// 1. Go to PIM → Employee List
		// ------------------------------------------------
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(.,'PIM')]"))).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(.,'Employee List')]"))).click();

		// ------------------------------------------------
		// 2. Search employee by ID
		// ------------------------------------------------
		WebElement idField = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(.,'Employee Id')]/../following-sibling::div//input")));
		idField.clear();
		idField.sendKeys(empId);

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(.,'Search')]"))).click();

//------------------------------------------------
//3. Click Edit (pencil) for employee 0018  (with stale protection)
//------------------------------------------------
		By rowLocator = By.xpath("//div[@role='row' and .//div[text()='" + empId + "']]");
		By editButtonLocator = By.xpath("//div[@role='row' and .//div[text()='" + empId + "']]//button[1]");

//3A. Wait for the row to be present/visible so we know the table is rendered
		wait.until(ExpectedConditions.visibilityOfElementLocated(rowLocator)).click();



//4A. Ensure the Personal Details form is loaded
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[normalize-space()='Personal Details']")));

//4B. Now locate the Middle Name input by its name attribute
		
		WebElement middleName=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[1]/div/div/div/div[2]/div[2]/div[2]/input")));
  	
		String original = middleName.getAttribute("value");
		System.out.println("Original middle name = '" + original + "'");


//Update middle name and VERIFY that typing worked

		middleName.clear();
		middleName.sendKeys(newMiddleName);

//------------------------------------------------
//Click Save 
//------------------------------------------------
		WebElement saveBtn = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit' and normalize-space()='Save']")));

		Actions actions = new Actions(driver);
		actions.moveToElement(saveBtn).click().perform();


		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(.,'Employee List')]"))).click();
		
		String firstandMiddleXpath = "//div[@role='row'][.//div[contains(text(),'" + employeeName.trim().split("\\s+")[0]
				+ "')]]//div[@role='cell'][3]";
		String firstandMiddle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(firstandMiddleXpath)))
				.getText();
//Final assertion: did the application really save it?
		System.out.println(firstandMiddle);
 Assert.assertEquals(newMiddleName, firstandMiddle.trim().split("\\s+")[1]);
	}
 
	
  
  @BeforeMethod
  public void beforeMethod() {
  	super.beforeMethod();
	  login("a_cartujano","yourpwd");
	//driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[3]/div/div[2]/div/div/div[9]/div/button[1]/i")).click();
  	
  }

  @AfterMethod
  public void afterMethod() {
  //logout();
  }

  @BeforeClass
  public void beforeClass() {
  }

  @AfterClass
  public void afterClass() {
  }

  @BeforeTest
  public void beforeTest() {
  }

  @AfterTest
  public void afterTest() {
  }

  @BeforeSuite
  public void beforeSuite() {
  }

  @AfterSuite
  public void afterSuite() {
  }

}
