package orangehrm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseTest {
	String APP_URL = "http://localhost/orangehrm-5.7/web/index.php/auth/login";
	public static WebDriver driver = null;
	public static WebDriverWait wait = null;

	@Parameters("browser")
	@BeforeTest
	public void setApplication(String browser) {
		System.out.println("Before Test method is called for " + browser);
		if (browser.equalsIgnoreCase("CHROME")) {
			System.out.println("Before test method in chrome block");
			System.setProperty("webdriver.chrome.driver", "./chromedriver.exe");
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("EDGE")) {

			System.out.println("Before test method in edge block");
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("FIREFOX")) {
			System.out.println("Before test method in edge block");

			driver = new FirefoxDriver();
		}

		else {
			Reporter.log("Invalid brower selection");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
		}
	}

	@AfterTest
	public void closeApplication() {
		System.out.println("After test method is called");
		//driver.quit();
	}

	@BeforeMethod
	public void beforeMethod() {
		driver.get(APP_URL);
		
	}

	boolean login(String uname, String pwd) {
		boolean isloggedIn=true;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.name("username"))).sendKeys(uname);
		
		wait.until(ExpectedConditions.presenceOfElementLocated(By.name("password"))).sendKeys(pwd);
		
		driver.findElement(By.xpath("//button[@type=\'submit\']")).click();
		
		try {
			wait.until(ExpectedConditions.presenceOfElementLocated(
					By.xpath("//a[contains(@href, \'/orangehrm-5.7/web/index.php/admin/viewAdminModule\')]")));
		}
		catch(Exception ex) {
			isloggedIn=false;
		}
		return isloggedIn;
	}

	

	
	void logout() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".oxd-userdropdown-tab"))).click();

		
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(text(),\'Logout\')]"))).click();

		
	}

}
