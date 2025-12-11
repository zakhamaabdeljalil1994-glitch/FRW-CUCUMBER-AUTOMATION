package com.e2etests.automation.step_definitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.e2etests.automation.page_objects.AuthenticationPage;
import com.e2etests.automation.utils.Setup;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class AuthenticationStepDefinition {
	
	
	public WebDriver  driver;
	private AuthenticationPage authenticationPage = new AuthenticationPage();
	public AuthenticationStepDefinition() {
		driver = Setup.getDriver();
		
	}
	@Given("je me connecte sur l application mercury")
	public void jeMeConnecteSurLApplicationMercury() {
	   driver.get("https://demo.guru99.com/test/newtours/login.php"); 
	}
	@When("je saisie le username {string}")
	public void jeSaisieLeUsername(String name) {
		authenticationPage.fillUserName(  name );
	}
	@When("je saisie le password {string}")
	public void jeSaisieLePassword(String password) {
		authenticationPage.fillPassword(password);
	}
	@When("je clique sur le bouton submit")
	public void jeCliqueSurLeBoutonSubmit() {
		authenticationPage.clickBtnSubmit();
	}
	@Then("je me redirige vers la page home {srting}")
	public void jeMeRedirigeVersLaPageHome(String text ) {
	   String message =  AuthenticationPage.successMsg.getText();
	   Assert.assertEquals(text , message);
	}




}
