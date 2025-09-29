package com.cognizant.basepackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {
	
public static WebDriver driver;
	
	public static void browserLaunch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	public static void browserLaunch(String browser) {
		if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
	}
	
	public static void loadUrl(String url) {
		driver.get(url);
	}
	
	public static void closeBrowser() {
		driver.close();
	}
	
	public static String readCurrentUrl(){
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
	}
	
	public static String readProperty(String key) throws IOException{
		File file = new File("C:\\Users\\AzharudeenJaferali\\eclipse-workspace\\SeptemberCucumberProject\\src\\test\\resources\\Resource\\Credentials.properties");
		FileInputStream fis = new FileInputStream(file);
		Properties prop = new Properties();
		prop.load(fis);
		
		String property = prop.getProperty(key);
		return property;
	}

}
