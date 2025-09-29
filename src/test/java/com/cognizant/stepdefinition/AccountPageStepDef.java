package com.cognizant.stepdefinition;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AccountPageStepDef {
	
	@Given("Launch browser and load facebook url")
	public void launch_browser_and_load_facebook_url() {
	    System.out.println("facebook lauch");
	}

	@Given("Click on create new account")
	public void click_on_create_new_account() {
	    System.out.println("click on account creation bn");
	}

	@When("Provide valid account creation information")
	public void provide_valid_account_creation_information(io.cucumber.datatable.DataTable dataTable) {
		List<String> details = dataTable.asList();
		System.out.println(details.get(4));
		
		for (String value : details) {
			System.out.println(value);
		}
	}

	@When("Click on Sign Up")
	public void click_on_sign_up() {
	    System.out.println("Click sign up brn");
	}

	@Then("Validate if the account created successfully")
	public void validate_if_the_account_created_successfully() {
	    System.out.println("validate if account created");
	}

	@Then("Close the browser")
	public void close_the_browser() {
	    System.out.println("Close browser");
	}
	
	@When("Provide valid passengers information")
	public void provide_valid_passengers_information(io.cucumber.datatable.DataTable dataTable) {
//		List<List<String>> passengers = dataTable.asLists();
//		for(int i=0; i<passengers.size();i++) {
//			List<String> passenger = passengers.get(i);
//			for (String value : passenger) {
//				System.out.println(value);
//			}
//		}
		
		List<Map<String, String>> passengersMap = dataTable.asMaps();
		for(int i=0; i<passengersMap.size();i++) {
			Map<String, String> passengerMap = passengersMap.get(i);
			Set<Entry<String, String>> values = passengerMap.entrySet();
			for (Entry<String, String> entry : values) {
				System.out.println(entry.getKey());
				System.out.println(entry.getValue());
			}
			
		}
		
		
		
		
	}

}
