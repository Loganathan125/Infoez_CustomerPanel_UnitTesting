package com.pages;

import org.openqa.selenium.By;

import com.utilities.ElementUtilis;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class HomePage {
	
	private ElementUtilis utils;

	private By locationfield1 = AppiumBy.androidUIAutomator("new UiSelector().text(\"󰅀\")");
	private By citypopup = AppiumBy.androidUIAutomator("new UiSelector().text(\"Choose your city\")");
	private By searchCitiesField = AppiumBy.androidUIAutomator("new UiSelector().text(\"Search cities\")");
	private By locationDisplayed = AppiumBy.androidUIAutomator("new UiSelector().text(\"Chennai, India\")");
	private By chennai = AppiumBy.androidUIAutomator("new UiSelector().text(\"Chennai \")");
	private By locationfield2 = AppiumBy.androidUIAutomator("new UiSelector().text(\"󰅀\")");
	private By useMyCurrentLocation = AppiumBy.androidUIAutomator("new UiSelector().text(\"Use my current location\")");
	private By locationMessage = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"toastText2\")");
	private By onlyThisTime = AppiumBy.androidUIAutomator(
			"new UiSelector().resourceId(\"com.android.permissioncontroller:id/permission_allow_one_time_button\")");
	private By turnOn = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"android:id/button1\")");
	private By closeIncon = AppiumBy.androidUIAutomator("new UiSelector().text(\"󰅖\")");
	private By nearMe = AppiumBy.androidUIAutomator("new UiSelector().text(\" Near me \")");
	private By exploreBusiness = AppiumBy.androidUIAutomator("new UiSelector().text(\"Explore businesses\")");
	private By searchField = AppiumBy.androidUIAutomator("new UiSelector().text(\"What are you looking for?\")");
	private By tapField = AppiumBy.androidUIAutomator("new UiSelector().text(\"󰁔\")");
	private By testBusiness = AppiumBy.androidUIAutomator("new UiSelector().text(\"Test Business\")");
	private By category = AppiumBy.androidUIAutomator("new UiSelector().text(\"Gym&fitness\")");
	private By seeAll = AppiumBy.androidUIAutomator("new UiSelector().text(\" See all \")");
	private By viewAll = AppiumBy.androidUIAutomator("new UiSelector().text(\" View all \")");
	private By controlCenter = AppiumBy.androidUIAutomator("new UiSelector().text(\"Control center\")");
	private By controlCenterPage = AppiumBy.androidUIAutomator("new UiSelector().text(\"Control center\")");
	private By localbusiness=AppiumBy.androidUIAutomator("new UiSelector().text(\"󰁔\")");
	private By profilePage=AppiumBy.androidUIAutomator("new UiSelector().text(\"Customer account\")");
	
	public HomePage(AppiumDriver driver) {
		this.utils = new ElementUtilis(driver);

	}

	public void clickocationField() {
		utils.click(locationfield1);
	}

	public boolean verifypopup() {
		return utils.isDisplayed(citypopup);
	}

	public void enterCity(String string) {
		utils.sendKeys(searchCitiesField, string);

	}

	public boolean locationDisplayed() {
		return utils.isDisplayed(locationDisplayed);

	}

	public void clickchennai() {
		utils.click(chennai);

	}

	public void useMyCurrentLocation() {
		utils.click(useMyCurrentLocation);
	}

	public void locationMessage() {
		utils.isDisplayed(locationMessage);

	}

	public void onlyThisTime() {
		utils.click(onlyThisTime);

	}

	public void turnOn() {
		utils.click(turnOn);

	}

	public void closeIcon() {
		utils.click(closeIncon);
	}

	public void nearMe() {
		utils.click(nearMe);

	}

	public boolean explorebusiness() {
		return utils.isDisplayed(exploreBusiness);

	}

	public void searchField(String string) {
		utils.sendKeys(searchField, string);

	}

	public void tapField() {
		utils.click(tapField);

	}

	public boolean testBusiness() {
		return utils.isDisplayed(testBusiness);

	}

	public void clickexplore() {
		utils.click(category);
	}

	public void clickSeeAll() {
		utils.click(seeAll);
	}

	public void clickViewAll() {
		utils.click(viewAll);
	}

	public void scrollControlCenter() {
		utils.scrollToElementByText("Control center");
	}

	public void clickControlCenter() {
		utils.click(controlCenter);
	}

	public boolean verifyControlcenter() {
		return utils.isDisplayed(controlCenterPage);
	}

	public void navigateBack() {
		utils.navigateBack();
	}
	
	public void ScrollLocalBusiness() {
               utils.scrollToElementByText("Own a local business?");		

	}
	public void clickLocalbusiness() {
	utils.click(localbusiness);
	}
	public boolean verifyProfilePage() {
	return utils.isDisplayed(profilePage);
	}

}
