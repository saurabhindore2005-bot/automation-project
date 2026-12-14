package com.Practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadingProperties {

	public static void main(String[] args) throws IOException {
		
		File file = new File("./src/test/resources/Common_Data/Login.Properties");
		
		FileInputStream fis = new FileInputStream(file);
		
		Properties property = new Properties();
		
		property.load(fis);
		
		String BrowserName = property.getProperty("browser");
		String url = property.getProperty("applicationUrl");
		String ValidMail =property.getProperty("email");
		String ValidPassword = property.getProperty("password");
		
		System.out.println("Browser Name :"+BrowserName);
		System.out.println("ApplicationUrl :"+url);
		System.out.println("Email :"+ValidMail);
		System.out.println("Password :"+ValidPassword);
		
				
	}

}
