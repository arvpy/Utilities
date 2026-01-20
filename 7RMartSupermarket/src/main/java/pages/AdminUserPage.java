package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Parameters;

import utilities.PageUtilities;

public class AdminUserPage {
	WebDriver driver;
	PageUtilities  pageUtilities=new PageUtilities();

	public AdminUserPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[contains(@class, 'small-box-footer') and contains(@href, 'list-admin')]")
	WebElement moreInfo;
	@FindBy(css = "a[class='btn btn-rounded btn-danger']")
	WebElement newButton;
	@FindBy(id = "username")
	WebElement username;
	@FindBy(id = "password")
	WebElement password;
	@FindBy(id = "user_type")
	WebElement usertype;
	@FindBy(name = "Create")
	WebElement save;

	public void moreInfoClick() {
		moreInfo.click();
	}

	public void newButtonclick() {
		newButton.click();
	}

	public void enterUserDetails(String username1,String password1) {
		username.sendKeys(username1);
		password.sendKeys(password1);
	}

	public void enterStaffType() {
//		Select dropdown = new Select(usertype);
//		dropdown.selectByValue("staff");
		pageUtilities.selectByValueDropdown(usertype, "staff");
		
	}

	public void save() {
		save.click();
	}

}
