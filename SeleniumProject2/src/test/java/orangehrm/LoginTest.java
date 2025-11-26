package orangehrm;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{
	@Test(dataProvider = "loginData")
	public void loginScenarios(String uname, String pwd,boolean expected) {
		System.out.println("Begin test");
	       boolean result=login(uname,pwd);
	       Assert.assertEquals(result, expected, 
	    	        result ? "Login succeeded" : "Login failed as expected");
	       if(result) {
	    	   logout();
	       }
	      	}
  

  @DataProvider
  public Object[][] loginData() {
    return new Object[][] {
      new Object[] {"n_mohandas", "yourpwd",true },
      new Object[] { "n_mohandas", "",false },
      new Object[] { "", "yourpwd",false },
      new Object[] { "abcd", "1234",false }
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
