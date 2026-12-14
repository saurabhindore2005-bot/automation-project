package com.demowebshop.utilities;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderImplementation {

		@DataProvider(name ="RegistrationData")
		public static Object[][] getRegistrationData() throws FileNotFoundException, IOException
		{ 
			ExcelUtilitity eu = new ExcelUtilitity();
			return eu.getMultipleDataSets("ResisterUser");
			

	}
}
