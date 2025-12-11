package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.e2etests.automation.utils.Setup;

public class AuthenticationPage {

	/**  @ FindBy **/ 
	@FindBy (how = How.NAME , using = "userName" )
	public static WebElement userName;
	
	@FindBy (how = How.NAME , using = "password" )
	public static WebElement passWord;
	
	@FindBy (how = How.NAME , using = "submit" )
	public static WebElement btnsubmit ;
	
	@FindBy (how = How.TAG_NAME , using = "h3" )
	public static WebElement successMsg ;
	
	
	public  AuthenticationPage() {
		PageFactory.initElements(Setup.getDriver(), this);
	}
	/** create methods  **/
	
	public void fillUserName(String name ) {
		userName.sendKeys(name);
	}
	public void fillPassword(String password ) {
		passWord.sendKeys(password);
	}
	public void clickBtnSubmit() {
		btnsubmit.click();
	}
}
