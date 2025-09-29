package com.cognizant.stepdefinition;

import java.io.IOException;

import com.cognizant.basepackage.BaseClass;
import com.cognizant.pagefactory.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPageStepDef {

	@Given("Launch the browser and load the url")
	public void launch_the_browser_and_load_the_url() throws IOException {
		BaseClass.browserLaunch();
		BaseClass.loadUrl(BaseClass.readProperty("SiteUrl"));
	}

	@When("Provide valid username and password then hit login")
	public void provide_valid_username_and_password_then_hit_login() throws IOException {
		LoginPage lp = new LoginPage();
		lp.userName.sendKeys(BaseClass.readProperty("Username"));
		lp.passWord.sendKeys(BaseClass.readProperty("Password"));
		lp.loginBtn.click();
	}

	@Then("Validate if the user logged in successfully")
	public void validate_if_the_user_logged_in_successfully() {
		// Validation
		BaseClass.closeBrowser();
	}

	@When("Provide invalid username and password then hit login")
	public void provide_invalid_username_and_password_then_hit_login() throws IOException {
		LoginPage lp = new LoginPage();
		lp.userName.sendKeys(BaseClass.readProperty("Username"));
		lp.passWord.sendKeys(BaseClass.readProperty("InvPassword"));
		lp.loginBtn.click();
	}

	@Then("Validate if the user is not logged in successfully")
	public void validate_if_the_user_is_not_logged_in_successfully() {
		// Validation
		BaseClass.closeBrowser();
	}
	
	@When("Provide valid {string} and {string} then hit login")
	public void provide_valid_and_then_hit_login(String username, String password) {
		LoginPage lp = new LoginPage();
		lp.userName.sendKeys(username);
		lp.passWord.sendKeys(password);
		lp.loginBtn.click();
	}

}
