package testScript;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.AdminUserPage;
import pages.HomePage;
import pages.LoginPage;

public class AdminUserTest extends Base {
	@Test

	  
	public void createUser() {
		
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("admin", "admin");
		loginPage.click();

		AdminUserPage adminUserPage = new AdminUserPage(driver);
		adminUserPage.moreInfoClick();
		adminUserPage.newButtonclick();
		
		adminUserPage.enterUserDetails("admin","admin");
		adminUserPage.enterStaffType();
		adminUserPage.save();

	}
}
