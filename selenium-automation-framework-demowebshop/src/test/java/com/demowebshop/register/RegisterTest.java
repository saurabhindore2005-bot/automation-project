package com.demowebshop.register;



import java.io.FileNotFoundException;
import java.io.IOException;



import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshob.object_repository.RegisterPage;
import com.demowebshob.object_repository.RegisterResultPage;
import com.demowebshob.object_repository.WelcomePage;
import com.demowebshop.utilities.BaseClass;
import com.demowebshop.utilities.DataProviderImplementation;
import com.demowebshop.utilities.ExcelUtilitity;

import com.demowebshop.utilities.JavaUtility;
import com.demowebshop.utilities.ListenerImplementation;



@Listeners(ListenerImplementation.class)
public class RegisterTest extends BaseClass{
	
	@Test(groups = {"Regression","Smoke"})
	public void registerAsNewUser() throws FileNotFoundException, IOException {
			//Read the data Properties files
		JavaUtility ju = new JavaUtility();
		/*	FileUtility fu = new FileUtility();
			String BrowserName = fu.readKeyValue(FrameworkConstants.propertyFilePath,"browser");
			String url = fu.readKeyValue(FrameworkConstants.propertyFilePath,"applicationUrl");   */
		
		
		//Read the data from excel file
		ExcelUtilitity eu = new ExcelUtilitity();
		String gender = eu.readCellData("ResisterUser", 1, 0);
		String firstName = eu.readCellData("ResisterUser", 1, 1);
		String lastName = eu.readCellData("ResisterUser", 1, 2);
		String EmailA = eu.readCellData("ResisterUser", 1, 3);
		String EmailB = eu.readCellData("ResisterUser", 1, 4);
		String password = eu.readCellData("ResisterUser", 1, 5);
	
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
			}										
		
		WebDriverUtility wu = new WebDriverUtility(driver);
		WaitUtility wtu = new WaitUtility(driver);         */
		
		WelcomePage wp = new WelcomePage(driver);
		RegisterPage rp = new RegisterPage(driver);
		RegisterResultPage rrp = new RegisterResultPage(driver);
		wp.clickOnRegisterLink();
		rp.registerAsNewUser(gender, firstName, lastName, EmailA, EmailB, password);
		Assert.assertTrue(rrp.getRegistrationSuccessMessage().isDisplayed());
		Reporter.log("Test CAse : Pass",true);     //	OPTIONAL
		
		
		//wu.maximizeTheBrowser();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//wtu.globalwait(10);
		
		//wu.openApplication(url);
		//driver.get("https://demowebshop.tricentis.com");
		
	/* driver.findElement(By.partialLinkText("Register")).click();
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys(firstName);
		driver.findElement(By.id("LastName")).sendKeys(lastName);
		driver.findElement(By.id("Email")).sendKeys(EmailA+ju.getRandomNo()+EmailB);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
		driver.findElement(By.id("register-button")).click();
		*/
		
		
		//WebElement registersuccessMsg =driver.findElement(By.xpath("//div[contains(text(),'Your registration completed')]"));
	/*	if (rrp.getRegistrationSuccessMessage().isDisplayed()) {
			System.out.println("Test case : Pass");
		} else {
			System.out.println("Test case : Fail");
			TakesScreenshot ts = (TakesScreenshot)driver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			File trg = new File("./failure_screeenshots/ss"+ju.getTimeStamp()+".png");
			FileHandler.copy(src, trg);
		} 
		//wu.quitBrowser();*/
	}
	@Test(dataProvider = "RegistrationData",
			dataProviderClass = DataProviderImplementation.class)
	public void registerMultipleNewUser(String gender, String firstName,String lastName,String EmailA,
												String EmailB,String password) 
	{
		JavaUtility ju = new JavaUtility();
		WelcomePage wp = new WelcomePage(driver);
		RegisterPage rp = new RegisterPage(driver);
		RegisterResultPage rrp = new RegisterResultPage(driver);
		wp.clickOnRegisterLink();
		rp.registerAsNewUser(gender, firstName, lastName, EmailA, EmailB, password);
		Assert.assertTrue(rrp.getRegistrationSuccessMessage().isDisplayed());
		Reporter.log("Test CAse : Pass",true);
		
	}

}
