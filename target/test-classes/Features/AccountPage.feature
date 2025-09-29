Feature: Test Feature

Scenario: This scenario is to test the account signup functionality
	Given Launch browser and load facebook url
	And Click on create new account	
	When Provide valid passengers information
	|Name|Age|Gender|Preference|
	|Azhar|30|Male|Lower|
	|Mahendran|27|Male|Middle|
	|Preethi|25|Female|Lower|		
	And Click on Sign Up
	Then Validate if the account created successfully
	And Close the browser