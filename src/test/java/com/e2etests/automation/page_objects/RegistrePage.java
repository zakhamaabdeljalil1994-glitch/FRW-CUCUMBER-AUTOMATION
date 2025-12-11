package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import com.e2etests.automation.utils.Setup;

public class RegistrePage {
	
	/**  @ FindBy **/ 
	
	@FindBy (how = How.XPATH , using = "//a[normalize-space()='REGISTER']" )
	public static WebElement btnregister ;
	
	@FindBy (how = How.NAME , using = "firstName" )
	public static WebElement firstName ;
	
	@FindBy (how = How.NAME , using = "lastName" )
	public static WebElement lastName ;
	
	@FindBy (how = How.NAME , using = "phone" )
	public static WebElement Phone ;
	
	@FindBy (how = How.ID , using = "userName" )
	public static WebElement Email ;
	 
	@FindBy (how = How.NAME , using = "address1" )
	public static WebElement Address ;
	
	@FindBy (how = How.NAME , using = "city" )
	public static WebElement City ;
	
	@FindBy (how = How.NAME , using = "state" )
	public static WebElement State ;
	
	@FindBy (how = How.NAME , using = "postalCode" )
	public static WebElement PostalCode ;
	
	@FindBy (how = How.NAME , using = "country" )
	public static WebElement Country ;
	
	@FindBy (how = How.NAME , using = "email" )
	public static WebElement UserName ;
	
	@FindBy (how = How.NAME , using = "password" )
	public static WebElement Password ;
	
	@FindBy (how = How.NAME , using = "confirmPassword" )
	public static WebElement ConfirmPassword ;
	
	@FindBy (how = How.CSS , using = "input[name='submit']" )
	public static WebElement Btnenvoyer ;
	
	@FindBy (how = How.XPATH , using = "//b[normalize-space()='Dear abdeljalil zakhama,']" )
	public static WebElement Dearabdeljalilzakhama,Msg ;
	
	
	public  RegistrePage() {
		PageFactory.initElements(Setup.getDriver(), this);
	}
	
	/** create methods  **/
	
	public void clickbtnregister () {
		btnregister .click();
	}
	public void fillfirstName(String name ) {
		firstName.sendKeys(name);
	}
	public void filllasttName(String name ) {
		lastName.sendKeys(name);
	}
	public void fillphone(String phone ) {
		Phone.sendKeys(phone);
	}
	public void fillemail(String email ) {
		Email.sendKeys(email);
	}
	public void fillAddress(String address ) {
		Address.sendKeys(address);
}
	public void fillCity(String city ) {
		City.sendKeys(city);
}
	public void fillState(String state ) {
	State.sendKeys(state);
}
	public void fillPostalCode(String postalCode ) {
		PostalCode.sendKeys(postalCode);
	}
	
	
	
	public void selectCountry(String countryName) {
	    Select select = new Select(Country);
	    select.selectByVisibleText(countryName);
	}
	
	
	
	
	public void fillUserName(String name ) {
		UserName.sendKeys(name);
	}
	public void fillPassword(String password ) {
		Password.sendKeys(password);
	}	
	public void fillConfirmPassword(String confirmPassword ) {
		ConfirmPassword.sendKeys(confirmPassword);
	}	
	public void clickBtnenvoyer() {
		Btnenvoyer.click();
	}
}