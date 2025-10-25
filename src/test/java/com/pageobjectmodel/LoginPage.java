package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.base.BaseClass;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;
import com.utility.ExcelUtility;

public class LoginPage extends BaseClass implements LoginPageInterfaceElements{

	@FindBy(id = login_id)
	private WebElement login;
	
	@FindBy(xpath = user_xpath)
	private WebElement username;
	
	@FindBy(xpath = pass_xpath)
	private WebElement password;
	
	@FindBy(xpath = loginbtn_xpath)
	private WebElement loginbtn;
	
	@FindBy(xpath = close_xpath)
	private WebElement close;
	
	@FindBy(xpath = title_xpath)
	private WebElement title;
	
	public LoginPage()
	{
	
		PageFactory.initElements(driver, this);
	}
	
	
	/*
	 * public void userLogin() { implicitWait(5); clickOnElement(login);
	 * passInput(username,
	 * PageObjectManager.getPageObjectManager().getFileReader().getDataProperty(
	 * "username")); passInput(password,
	 * PageObjectManager.getPageObjectManager().getFileReader().getDataProperty(
	 * "password")); clickOnElement(loginbtn); clickOnElement(close); }
	 */
	
	public boolean validLoginPage(ExtentTest extentTest) throws IOException
	{
		try {
			
		clickOnElement(login);
		implicitWait(3);
		passInput(username,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
		passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
		clickOnElement(loginbtn);
		//explicitWait(close, 5);
		//clickOnElement(close);
		validation(title,ExcelUtility.getCellValue("DATA","ID","Title"));
		extentTest.log(Status.PASS, "LOGIN SUCESSFULL");
		} catch (AssertionError e) {
			extentTest.log(Status.FAIL, "LOGIN FAILED" + e.getMessage());
			return false;
		}
		return true;
	}
	
	
	
}
