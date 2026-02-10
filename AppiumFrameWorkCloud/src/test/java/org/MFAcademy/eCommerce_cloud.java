package org.MFAcademy;

import java.time.Duration;

import org.MFAcademy.PageObject.Android.FormPage;
import org.MFAcademy.TestUtils.AndroidBaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;

public class eCommerce_cloud extends AndroidBaseTest{

//General_Store- apk file change in basttest
	@Test(groups= {"Smoke"})
	void FillForm_ErrorValidation() throws InterruptedException {
		
		Thread.sleep(3000);
		FormPage formpage=new FormPage(driver);
		formpage.setCountrySelection("Austria");
		
		formpage.setNameField("mango");
		
		formpage.setGender("Female");
	
	 formpage.setletsShopBtn();
	 System.out.println("Driver in FormPage = " + driver);
	}
	}
	
