package orangehrm;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;
import org.openqa.selenium.interactions.Actions;

public class SearchEmployeeByEmployeeStatus extends BaseTest{
	
	
  @Test(dataProvider = "employeeData")
	public void searchScenarios(String employmentStatus, boolean expected) {
        boolean result=true;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(.,\'PIM\')]"))).click();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[3]/div/div[2]/div/div/div[2]/i"))).click();
		try {
		Actions actions = new Actions(driver);
		Thread.sleep(Duration.ofSeconds(5));
		if(employmentStatus.equals("Intern")) {
			actions.sendKeys(Keys.ARROW_DOWN).perform();
			actions.sendKeys(Keys.ARROW_DOWN).perform();
		}
		else {
			actions.sendKeys(Keys.ARROW_DOWN).perform();
		}
		actions.sendKeys(Keys.ENTER).perform();
		driver.findElement(By.xpath("//button[contains(.,\'Search\')]")).click();
		Thread.sleep(Duration.ofSeconds(5));
		actions.sendKeys(Keys.END).perform();	
		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".oxd-table-cell:nth-child(2) > div")));
		}
		catch(Exception ex) {
			result=false;
		}
		
		Assert.assertEquals(result, expected, result ? "Employee found" : "No records found");
		
	}
  @BeforeMethod
  public void beforeMethod() {
	  super.beforeMethod();
	  login("n_mohandas","yourpwd");
  }

  @AfterMethod
  public void afterMethod() {
	  logout();
  }


  @DataProvider
  public Object[][] employeeData() {
    return new Object[][] {
      new Object[] { "Intern",true},
      new Object[] { "Full Time",false}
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
