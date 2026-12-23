package com.hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.DriverFactory.DriverFactory;
import com.DriverFactory.DriverManager;
import com.pages.LoginPage;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	@Before(order = 0)
	public void setUp() {

		DriverManager.setDriver(DriverFactory.createDriver());

	}

	@Before(order = 1)
	public void login() {
		LoginPage page = new LoginPage(DriverManager.getDriver());
		page.clicksignIn();
		page.enterUsername("naveenraj@infoez.com");
		page.enterPassword("Naveen@12345");
		page.clickLogin();
	}

	@After
	public void tearDown(Scenario scenario) {

		AppiumDriver driver = DriverManager.getDriver();

		try {
			if (scenario.isFailed() && driver != null) {

				// Capture screenshot
				byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

//				Attach the screenshot to html reprt
				scenario.attach(screenshot, "image/png", "Failure Screenshot");

//				
			}

		} catch (Exception e) {
			System.err.println("Failed to capture or attach screenshot: " + e.getMessage());
		} finally {
			// Always quit driver after attaching screenshot
			DriverManager.quitDriver();
		}
	}
}
