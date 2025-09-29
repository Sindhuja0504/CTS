package com.cognizant.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="@target/Rerun.txt",
				glue={"com.cognizant.stepdefinition","com.cognizant.hooks"},
				monochrome = true,
				dryRun = false,
				plugin= {"html:Reports/Report.html", "json:Reports/JsonReport.json", "rerun:target/Rerun.txt"})

public class Rerunner {

}
