package orangehrm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateAdmin extends  BaseTest{
  @Test(dataProvider = "userDataProvider")
  public void  createAdminUser(String employeeName,String uname,String pwd) throws InterruptedException {
	  
	  		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	  		driver.findElement(By.xpath("//span[text()='Admin']")).click();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[text()='System Users']")));
	        Thread.sleep(1000);

	        driver.findElement(By.xpath("//button[text()=' Add ']")).click();
	        Thread.sleep(1000);

	        // Select User Role
	        driver.findElement(By.xpath("//label[text()='User Role']/following::div[contains(@class,'oxd-select-text-input')]")).click();
	        driver.findElement(By.xpath("//div[@role='option']/span[text()='ESS']")).click();
	        // Select Status
	        driver.findElement(By.xpath("//label[text()='Status']/following::div[contains(@class,'oxd-select-text-input')]")).click();
	        driver.findElement(By.xpath("//div[@role='option']/span[text()='Enabled']")).click();

	        // Enter Employee Name and select suggestion
	        WebElement empName = driver.findElement(By.xpath("//label[text()='Employee Name']/following::input[1]"));
	        empName.sendKeys(employeeName);
	        WebElement suggestion = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//div[@role='option']/span[text()='"+employeeName+"')]")
	        ));
	        suggestion.click();
	        Thread.sleep(1000);

	        // Enter Username and Password
	        driver.findElement(By.xpath("//label[text()='Username']/following::input[1]")).sendKeys(uname);
	       driver.findElement(By.xpath("//label[text()='Password']/following::input[1]")).sendKeys(pwd);
	     	driver.findElement(By.xpath("//label[text()='Confirm Password']/following::input[1]")).sendKeys(pwd);

	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        Actions actions = new Actions(driver);
			Thread.sleep(Duration.ofSeconds(5));
			actions.sendKeys(Keys.END).perform();
			
			String statusXpath = "//div[@role='row'][.//div[contains(text(),'" + employeeName + "')]]//div[@role='cell'][5]";
			String status = driver.findElement(By.xpath(statusXpath)).getText();

			System.out.println("Status = " + status);
			
	       // System.out.println("Admin ESS user created: " + username);
	    }
  
  @BeforeMethod
  public void beforeMethod() {
	  super.beforeMethod();
	  login("n_mohandas","yourpwd");
  }
  

  @AfterMethod
  public void afterMethod() {
  }


  @DataProvider
  public Object[][] userDataProvider() {
    return new Object[][] {
      new Object[] {"Sushmita Haldar", "sush_haldar","Fanshawe@123" }
      //new Object[] { 2, "b" },
    };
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
