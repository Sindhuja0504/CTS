package com.cognizant.pagefactory;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.cognizant.basepackage.BaseClass;

public class LoginPage extends BaseClass{
	
	public LoginPage(){
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="user-name")			//WebElement userName = driver.findElement(By.ID("user-name"));
	public WebElement userName;
	
	@FindBy(id="password")			
	public WebElement passWord;
	
	@FindBy(xpath="//input[@value='Login']")	
	public WebElement loginBtn;
	
	@FindBy(xpath="//button[text()='Open Menu']")	
	public WebElement openMenu;
	
	@FindBy(xpath="//h3[@data-test='error']")	
	public WebElement loginError;

}
