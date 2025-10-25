package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;
import org.testng.Assert;

public class FileReaderManager {

	private static FileInputStream fileInputStream;
	private static Properties properties;

	private static void setUpProperty() {
		File file = new File(
				"D:\\Greens vadapalani\\GreensWorksSpace\\Naukri-Framework\\src\\main\\resources\\TestData.properties");
		try {

			fileInputStream = new FileInputStream(file);
			properties = new Properties();
			properties.load(fileInputStream);

		} catch (FileNotFoundException e) {
			Assert.fail("ERROR : OCCURE DURING FILE LOADING");
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING FILE READING");
		}

	}
	
	public static String getDataProperty(String dataName)
	{
		setUpProperty();
		String datavalue = properties.getProperty(dataName);
		return datavalue;
	}
	
	
	// to check the current class working
	  public static void main(String[] args) {
	  System.out.println(getDataProperty("url")); }
	 
	 

}
