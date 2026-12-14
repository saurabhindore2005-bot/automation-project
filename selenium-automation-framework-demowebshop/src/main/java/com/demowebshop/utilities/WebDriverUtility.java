package com.demowebshop.utilities;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WebDriverUtility {

	WebDriver driver;
	public WebDriverUtility(WebDriver driver) {
		this.driver=driver;
	}
	//Maximize the browser
	public void maximizeTheBrowser() {
		driver.manage().window().maximize();
	}
	//Terminate the Browser
	public void quitBrowser() {
		driver.quit();
	}
	//Open applicattion
	public void openApplication(String url) {
		driver.get(url);
	}
	//Fetch titile
	public String fetchcurrentTitle() {
		return driver.getTitle();
	}
	//Fetch url
	public String fetchcurrentUrl() {
		return driver.getCurrentUrl();
	}
	//Fetch Window handle
	public String fetchWindowHandle() {
		return driver.getWindowHandle();
	}
	//Fetch Window handles
	public Set<String> fetchWindowHandles() {
		return driver.getWindowHandles();
	}
	//Navigate to new application 
	public void NavigateTo(String url) {
		driver.navigate().to(url);
	}
	//Refresh the page
	public void RefreshThePage() {
		driver.navigate().refresh();
	}
	//Handle the new Window
	public void switchToNewTab(String pageTitle) {
		for(String winId : driver.getWindowHandles()) {
			driver.switchTo().window(winId);
			if(driver.getTitle().contains(pageTitle)) {
				break;
			}
		}
	}
	
	

}


