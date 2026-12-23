package com.pages;

import org.openqa.selenium.By;

import com.utilities.ElementUtilis;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class ProfilePage {

	private ElementUtilis utils;
	private By profile=AppiumBy.androidUIAutomator("new UiSelector().text(\"Profile\")");
	private By explorebusiness = AppiumBy.androidUIAutomator("new UiSelector().text(\"Explore business\")");
	private By explorepage = AppiumBy.androidUIAutomator("new UiSelector().text(\"Explore businesses\")");
	private By Savedplaces = AppiumBy.androidUIAutomator("new UiSelector().text(\"Saved places\")");
	private By savedPage = AppiumBy.androidUIAutomator("new UiSelector().text(\"places worth coming back to\")");
	private By MyEnquiries = AppiumBy.androidUIAutomator("new UiSelector().text(\"My enquiries\")");
	private By enquiresPage = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enquires\")");
	private By notification = AppiumBy.androidUIAutomator("new UiSelector().text(\"Notifications\")");
	private By notificationPage = AppiumBy.androidUIAutomator("new UiSelector().text(\"ACTIVITY\")");
	private By MyReviews = AppiumBy.androidUIAutomator("new UiSelector().text(\"My Reviews\")");
	private By reviews = AppiumBy.androidUIAutomator("new UiSelector().text(\"Reviews\")");

	public ProfilePage(AppiumDriver driver) {
		this.utils = new ElementUtilis(driver);

	}
	
	public void clickProfile() {
		utils.click(profile);

	}
	
	public void clickExploreBusiness() {
		utils.click(explorebusiness);
	}
	public boolean verifyExplorePage() {
		return utils.isDisplayed(explorepage);
	}
	public void clickSavedPlaces() {
		utils.click(Savedplaces);

	}
	public boolean verifySavedplaces() {
		return utils.isDisplayed(savedPage);
	}
	public void clickMyenquires() {
		utils.click(MyEnquiries);

	}
	public void verifyEnquires() {
		utils.isDisplayed(enquiresPage);
	}
	public void clickNotification() {
		utils.click(notification);

	}
	public boolean verifyNotification() {
		return utils.isDisplayed(notificationPage);
		

	}
	public void clickMyReviews() {
		utils.click(MyReviews);
	}
	public boolean verifyReviews() {
		return utils.isDisplayed(reviews);

	}
	
}
