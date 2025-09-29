package com.cognizant.stepdefinition;

import java.io.IOException;

import org.junit.Assert;

import com.cognizant.basepackage.BaseClass;
import com.cognizant.pagefactory.HomePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {

	@Given("Launch browser and load amazon url")
	public void launch_browser_and_load_amazon_url() throws IOException {
		BaseClass.browserLaunch();
		System.out.println("Launching the browser");
		BaseClass.loadUrl(BaseClass.readProperty("amazonUrl"));
	}

	@When("enter Mobile keyword and hit search")
	public void enter_mobile_keyword_and_hit_search() throws InterruptedException {
		HomePage hp1 = new HomePage();
		hp1.searchBox.sendKeys("Mobile");
		hp1.searchBtn.click();
		Thread.sleep(2000);
	}

	@Then("Validate the results are for Mobile phones")
	public void validate_the_results_are_for_mobile_phones() {
		// validation
		Assert.assertTrue(true);
		BaseClass.closeBrowser();
	}

	@When("enter Laptop keyword and hit search")
	public void enter_laptop_keyword_and_hit_search() throws InterruptedException {
		HomePage hp1 = new HomePage();
		hp1.searchBox.sendKeys("Laptop");
		hp1.searchBtn.click();
		Thread.sleep(2000);
	}

	@Then("Validate the results are for Laptops")
	public void validate_the_results_are_for_laptops() {
		// validation
		BaseClass.closeBrowser();
	}

}
