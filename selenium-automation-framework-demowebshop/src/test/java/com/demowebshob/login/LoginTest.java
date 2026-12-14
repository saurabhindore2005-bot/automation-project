package com.demowebshob.login;


import java.io.FileNotFoundException;
import java.io.IOException;



import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshob.object_repository.LoginPage;
import com.demowebshob.object_repository.WelcomePage;
import com.demowebshop.utilities.BaseClass;

import com.demowebshop.utilities.JavaUtility;
import com.demowebshop.utilities.ListenerImplementation;


@Listeners(ListenerImplementation.class)
public class LoginTest extends BaseClass {
	
	@Test(groups = {"Smoke"})
	public void loginAsValidUser() throws FileNotFoundException, IOException, InterruptedException {
		JavaUtility ju = new JavaUtility();
		WelcomePage wp = new WelcomePage(driver);
		LoginPage lp = new LoginPage(driver);
			wp.clickOnLoginLink();
			lp.loginAsvalidUser(validMail, validPassword);
		//Verify 
			Assert.assertTrue(wp.getvalidUserEmailProfileLink().isDisplayed());
			Reporter.log("Test Case : Pass",true);
			
			Thread.sleep(2000);
	}
}
			
		/*
			if(wp.getvalidUserEmailProfileLink().isDisplayed())
	         {
	        	 System.out.println("Test case : login successfully");
	         }
	         
	         else 
	         {
	        	 System.out.println("Test case : Failed login ");
	        	 
	 			TakesScreenshot ts = (TakesScreenshot)driver;
	 			File src = ts.getScreenshotAs(OutputType.FILE);
	 			File trg = new File("./failure_screeenshots/ss"+ju.getTimeStamp()+".png");
	 			FileHandler.copy(src, trg);
	         }
	         Thread.sleep(2000);
	         
	         wu.quitBrowser();
		}
		*/
		
		
	
	
			//Properties property = new Properties();
			//property.load(new FileInputStream("./src/test/resources/Common_Data/Login.Properties"));
		
       //Read the Data from the Property file
        //FileUtility fu = new FileUtility();
        
		/* String BrowserName = fu.readKeyValue(FrameworkConstants.propertyFilePath,"browser");
		String url = fu.readKeyValue(FrameworkConstants.propertyFilePath,"applicationUrl");
		String ValidMail =fu.readKeyValue(FrameworkConstants.propertyFilePath,"email");
		String ValidPassword = fu.readKeyValue(FrameworkConstants.propertyFilePath,"password");
																*/
		//Launch Browser
			/*	WebDriver driver = null;
				if (BrowserName.contains("chrome")) 
				{
					driver = new ChromeDriver();
				} else if(BrowserName.contains("edge"))
				{
					driver = new EdgeDriver();
				}
				else if(BrowserName.contains("firefox"))
				{
					driver = new FirefoxDriver();
				}  */
		
			//WebDriverUtility wu = new WebDriverUtility(driver);
			//WaitUtility wtu = new WaitUtility(driver);
		

		//wu.maximizeTheBrowser();
		//wtu.globalwait(10);
		//wu.openApplication(url);
		//driver.get("https://demowebshop.tricentis.com");
		
		//Click on Login Link 
		//wp.clickOnLoginLink();
		//Login as user
		//lp.loginAsvalidUser(ValidMail, ValidPassword);
		
		
	/*	driver.findElement(By.partialLinkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(ValidMail);
		driver.findElement(By.id("Password")).sendKeys(ValidPassword);
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.cssSelector("[class=\'button-1 login-button\']")).click();
	*/
		
        // WebElement LoginMessage = driver.findElement(By.linkText("saurabhtest0001@gmail.com"));
         
       


