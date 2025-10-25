package com.runner;

import java.io.IOException;

import org.testng.Assert;
import org.testng.ITestListener;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.base.BaseClass;
import com.listener.ExtentReport_Test;
import com.listener.ITestListenerClass;
import com.pageobjectmanager.PageObjectManager;

@Listeners(ITestListenerClass.class)
public class NaukriRunner extends BaseClass {

	@BeforeClass
	private void browserLaunch() {
		launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
		launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
	}

	@Test
	private void loginNaukri() throws InterruptedException, IOException {
		ExtentReport_Test.extenttest = extentReports.createTest("Naukri Application Testing" + " : "
				+ Thread.currentThread().getStackTrace()[1].getMethodName().toString()).info("VALID LOGIN");
		Assert.assertTrue(
				PageObjectManager.getPageObjectManager().getLoginPage().validLoginPage(ExtentReport_Test.extenttest));

	}

	@AfterClass
	private void closeBrowser() {
		closeBrowser("quit");
	}

	@BeforeSuite
	private void reportStart() {
		extentReportStart(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("reportstart"));
	}

	@AfterSuite
	private void reportEnd() throws IOException {
		extentReportTearDown(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("reportend"));
	}
}
