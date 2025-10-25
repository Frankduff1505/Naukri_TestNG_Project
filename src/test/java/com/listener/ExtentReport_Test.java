package com.listener;

import java.io.IOException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentTest;
import com.base.BaseClass;

public class ExtentReport_Test extends BaseClass {

	public static ExtentTest extenttest;

	@BeforeSuite
	public void extentTestReportStartUp() throws IOException {
		
		extentReportStart(null);
	}

	@AfterSuite
	public void extentReportEnd() throws IOException {
		extentReportTearDown(null);
	}

}
