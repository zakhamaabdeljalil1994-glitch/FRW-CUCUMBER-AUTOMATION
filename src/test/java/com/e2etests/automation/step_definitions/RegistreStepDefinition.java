package com.e2etests.automation.step_definitions;

import org.openqa.selenium.WebDriver;


import com.e2etests.automation.page_objects.RegistrePage;
import com.e2etests.automation.utils.Setup;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegistreStepDefinition {

	public WebDriver  driver;
	
	private RegistrePage registrePage = new RegistrePage();
	public RegistreStepDefinition() {
		driver = Setup.getDriver();
}
	@Given("je me connecte sur l application mercury")
	public void jeMeConnecteSurLApplicationMercury() {
	   driver.get("https://demo.guru99.com/test/newtours/login.php"); 
	}
	@When("je clique sur le bouton envoyer")
	public void jeCliqueSurLeBoutonRgister() {
		registrePage.clickbtnregister();
	}
	@When("je saisie le firstname {string}")
	public void jeSaisieLeFirstname(String name) {
		registrePage.fillfirstName(name);
	}
	@When("je saisie le lastname {string}")
	public void jeSaisieLeLastname(String name) {
		registrePage.filllasttName(name);
	}
	@When("je saisie le phone {string}")
	public void jeSaisieLePhone(String phone) {
		registrePage.fillphone(phone);
	}
	@When("je saisie le email {string}")
	public void jeSaisieLeEmail(String email) {
		registrePage.fillemail(email);	
	}
	@When("je saisie le address {string}")
	public void jeSaisieLeAddress(String address) {
		registrePage.fillAddress(address);
	}
	@When("je saisie le city {string}")
	public void jeSaisieLeCity(String city) {
		registrePage.fillCity(city);
	}
	@When("je saisie le state {string}")
	public void jeSaisieLeState(String state) {
		registrePage.fillState(state);
	
	}
	@When("je saisie le postalcode {string}")
	public void jeSaisieLePostalcode(String postalcode) {
		registrePage.fillPostalCode(postalcode);
	}
	@When("je choisie le country {string}")
	public void jeChoisieLeCountry(String country) {
		registrePage.selectCountry(country);
	}
	@When("je saisie le username {string}")
	public void jeSaisieLeUsername(String name) {
		registrePage.fillUserName(name);
	}
	@When("je saisie le password {string}")
	public void jeSaisieLePassword(String password) {
		registrePage.fillPassword(password);
	}
	
		
		@When("je saisie le confirmpassword {string}")
		public void jeSaisieLeConfirmpassword(String confirmpassword) {
			registrePage.fillConfirmPassword(confirmpassword);
		}
		@When("je clique sur le bouton envoyer")
		public void jeCliqueSurLeBoutonEnvoyer() {
			registrePage.clickBtnenvoyer();
		}
		@Then("je me redirige vers la page register {srting}")
		public void jeMeRedirigeVersLaPageHome(String srting ) {
		   
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
}