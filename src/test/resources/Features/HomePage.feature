@Regression
Feature: This feature is to test the home page functionalities

#common prestep of the scenarios can be written in Background in this feature file
Background: 
	Given Launch browser and load amazon url

@Smoke
Scenario: This scenario is to test mobile search
#	Given Launch browser and load amazon url
	When enter Mobile keyword and hit search
	Then Validate the results are for Mobile phones
	
Scenario: This scenario is to test laptop search
#	Given Launch browser and load amazon url
	When enter Laptop keyword and hit search
	Then Validate the results are for Laptops
	

