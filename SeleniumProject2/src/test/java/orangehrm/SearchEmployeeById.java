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

public class SearchEmployeeById extends BaseTest{
	
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
  @Test(dataProvider = "employeeData")
	public void searchScenarios(String empId, boolean expected) {
        boolean result=true;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(.,\'PIM\')]"))).click();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[2]/input"))).sendKeys(empId);
		try {
		driver.findElement(By.xpath("//button[contains(.,\'Search\')]")).click();
		//js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Actions actions = new Actions(driver);
		Thread.sleep(Duration.ofSeconds(5));
		actions.sendKeys(Keys.END).perform();

		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".oxd-table-cell:nth-child(2) > div")));
		}
		catch(Exception ex) {
			result=false;
		}
		
		Assert.assertEquals(result, expected, result ? "Employee "+empId+" found" : "No records found");
		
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
      new Object[] { "0014",true },
     new Object[] { " ",false}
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
