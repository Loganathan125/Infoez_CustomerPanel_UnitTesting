package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.utilities.ElementUtilis;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class LogoutPages {

	private ElementUtilis utils;

	private By profile=AppiumBy.androidUIAutomator("new UiSelector().text(\\\"Profile\\\")");
	private By logout=AppiumBy.androidUIAutomator("new UiSelector().text(\\\"\\\")");
	private By register=AppiumBy.androidUIAutomator("new UiSelector().text(\\\"Log in or register\\\")");
	
	
	public LogoutPages(AppiumDriver driver) {
		this.utils = new ElementUtilis(driver);

	}
	
	public void clickProfile() {
		utils.click(profile);

	}
	public void clicklogout() {
		utils.click(logout);

	}
	public void clickRegister() {
	utils.click(register);

	}
	
	
	
	
	
}
