package com.demowebshob.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
	
		WebDriver driver;
		public WelcomePage (WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		
		
		//Login
		@FindBy(linkText="Log in")
		private WebElement loginlink;
		
		@FindBy(linkText ="saurabhtest0001@gmail.com")
		private WebElement validUserEmailProfileLink;
		
		@FindBy(linkText ="Register")
		private WebElement registerLink;
		
		
		public WebElement getRegisterLink() {
			return registerLink ;
		}
		
		public WebElement getvalidUserEmailProfileLink()
		{
			return validUserEmailProfileLink;
		}
		
		public WebElement getLoginLink() {
			return loginlink;
		}
		
		
		//Business Login
		public void clickOnLoginLink() {
			loginlink.click();
		}
		//Business Login
				public void clickOnRegisterLink() {
					registerLink.click();
				}
		
}
