package utilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtilities {
	
	public void selectByValueDropdown(WebElement element,String value) {
		
		Select select = new Select(element);
		select.selectByValue(value);
		
	}
//create 5 more,add drag and drop,js executor

	public void selectByVisibleTextDropdown(WebElement element,String value) {
		
		Select select = new Select(element);
		select.selectByVisibleText(value);
		}


public void selectByIndexDropdown(WebElement element,int value) {
	
	Select select = new Select(element);
	select.selectByIndex(value);
	}

public void selectByContainsVisibleTextDropdown(WebElement element,String value) {
	
	Select select = new Select(element);
	//select.selectByContainsVisibleText(value);
	
	
	}



}

