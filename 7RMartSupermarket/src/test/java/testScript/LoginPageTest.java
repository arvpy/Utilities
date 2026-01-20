package testScript;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

import pages.LoginPage;
import utilities.ExcelUtilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

public class LoginPageTest extends Base{
	 @Test(dataProvider = "credentials")
	  public void verifyUserLoginAllCombos(String username, String password) {
		  LoginPage loginPage=new LoginPage(driver);
		  loginPage.login(username, password);
		  loginPage.click();
	  }

	  @DataProvider(name="credentials")
	  public Object[][] dp() {
	    return new Object[][] {
	      new Object[] { "admin", "admin" },
	      new Object[] { "ad", "admin" },
	      new Object[] { "admin", "ad" },
	      new Object[] { "ad", "ad" },
	    };
	  }
	  
	  @Test
	  @Parameters({"uname","pwd"})
	  public void verifyUserLogin(String username, String password) {
		  LoginPage loginPage=new LoginPage(driver);
		  loginPage.login(username, password);
		  loginPage.click();
	  }
	  @Test

	  public void verifyIncorrectUserCorrectPwd() throws IOException {
		  String username=ExcelUtilities.getStringData(1, 0,"loginPage");
		  String password=ExcelUtilities.getStringData(1, 1,"loginPage");
		  LoginPage loginPage=new LoginPage(driver);
		  loginPage.login(username, password);
		  loginPage.click();
			  
	  }
 
  @Test

  public void verifycorrectUserInCorrectPwd() {

	
	  LoginPage loginPage=new LoginPage(driver);
	  loginPage.login("admin", "password");
	  loginPage.click();
		  
  }
  
  
}
