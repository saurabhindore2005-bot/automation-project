package com.Practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DemoDataProvider {
	
	@DataProvider(name = "Students")
	Object[][] getData(){
			Object[][] data = new Object[][] 
			{
				{"student1","Ram"},
				{"student2","Chotu"},
				{"student3","Adii"}
			};
			return data ;
	}
	
	@Test(dataProvider = "Students")
	
	void studentsDetails(String student , String name) 
	{
		System.out.println("The name of "+student+ " is "+name);
	}
}
