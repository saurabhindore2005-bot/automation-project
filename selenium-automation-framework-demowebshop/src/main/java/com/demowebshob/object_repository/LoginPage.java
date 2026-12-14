package com.demowebshob.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
		
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
		//Locate Email
	@FindBy(id ="Email")
	private WebElement emailTextField;
	
	//Password
	@FindBy(id ="Password")
	private WebElement passwordTextFeild;
	
	//Login Button
	@FindBy(css="[value='Log in']")
	private WebElement loginButton;

	//Getters
	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getPasswordTextFeild() {
		return passwordTextFeild;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	
	//Business Logic
	public void loginAsvalidUser(String ValidMail,String ValidPassword) {
		emailTextField.sendKeys(ValidMail);
		passwordTextFeild.sendKeys(ValidPassword);
		loginButton.click();
		
	}
	
	
}
