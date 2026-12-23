package com.pages;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

import com.DriverFactory.DriverManager;
import com.utilities.ElementUtilis;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class SearchPage {
	private ElementUtilis utils;

	private By searchIcon = AppiumBy.androidUIAutomator("new UiSelector().text(\"Search\")");
	private By businessCard = AppiumBy.xpath("(//*[@clickable='true'][.//*[contains(@text,'Open today')]])[1]");
	private By whatsapptitle = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.whatsapp:id/title\")");
	private By yourLocation = AppiumBy.androidUIAutomator("new UiSelector().text(\"Your location\")");
	private By sendAnEnquiry = AppiumBy
			.androidUIAutomator("new UiSelector().text(\"Tell the business what you need...\")");
	private By SendEnquiry = AppiumBy.androidUIAutomator("new UiSelector().text(\" Send enquiry \")");
	private By selectFilter = AppiumBy
			.xpath("//android.widget.TextView[contains(@text,'places found')]/following-sibling::*[1]");
	private By topRated = AppiumBy.androidUIAutomator("new UiSelector().description(\"Top rated\")");
	private By showResults = AppiumBy
			.xpath("//*[contains(@content-desc,'Show') and contains(@content-desc,'results')]");
	private By placeCards = AppiumBy
			.xpath("//android.view.ViewGroup[.//android.widget.TextView[contains(@text,'reviews')] and not "
					+ "(.//android.view.ViewGroup[.//android.widget.TextView[contains(@text,'reviews')]])]");
	private By placeFound = AppiumBy.xpath("//*[contains(@text,'places found')]");
	private By ratings=AppiumBy.androidUIAutomator("new UiSelector().text(\" 4+ \")");
	private By businessName=AppiumBy.androidUIAutomator("new UiSelector().text(\"Search businesses or services\")");
    private By arrow=AppiumBy.androidUIAutomator("new UiSelector().text(\"󰁔\")");
    private By testBuisness=AppiumBy.androidUIAutomator("new UiSelector().text(\"Test Business\")");
    private By shareButton=AppiumBy.androidUIAutomator("new UiSelector().text(\"󱔔\")");
    private By sharingText=AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.android.intentresolver:id/headline\")");
    private By favouriteIcon=AppiumBy.androidUIAutomator("new UiSelector().text(\"󰋕\")");
    private By saved=AppiumBy.androidUIAutomator("new UiSelector().text(\"Saved\")");
    private By savedPlaces=AppiumBy.xpath("//android.view.ViewGroup[@clickable='true'][.//android.widget.TextView[contains(@text,'reviews')]]");
    
    
    
	public SearchPage(AppiumDriver driver) {
		this.utils = new ElementUtilis(driver);

	}

	public void navigateBack() {
		utils.navigateBack();
	}

	public void clickSearchIcon() {
		utils.click(searchIcon);

	}

	public void clickBusinessCard() {
		utils.click(businessCard);
	}

	public void tapOnAction(String action) {
		utils.tapOnActionButton((AndroidDriver) DriverManager.getDriver(), action, null);

	}

	public boolean verifyWatsApp() {
		return utils.isDisplayed(whatsapptitle);

	}

	public boolean verifyLocation() {
		return utils.isDisplayed(yourLocation);

	}

	public void EnterEnquiry() {
		utils.sendKeys(sendAnEnquiry, "Tell The Business");

	}

	public void clickSendEnquiry() {
		utils.click(SendEnquiry);

	}

	public void clickFilter() {
		utils.click(selectFilter);

	}

	public void clickTopRated() {
		utils.click(topRated);
	}

	public void clickResult() {
		utils.click(showResults);

	}

	public int getPlacesFoundCount() {
		String raw = utils.getText(placeFound);
		return Integer.parseInt(raw.replaceAll("[^0-9]", ""));

	}

	public Set<String> getVisiableCardKeys() {
		Set<String> keys = new LinkedHashSet<>();
		for (WebElement card : utils.findAll(placeCards)) {
			try {
				List<WebElement> tvs=card.findElements(By.className("android.widget.TextView"));
				//StringBuilder key = new StringBuilder();
				for (WebElement tv : tvs) {
					
					String t = tv.getText();
					if (t != null && t.trim().length() > 1) {
						//key.append(t.trim()).append("|");
						keys.add(t.trim());
						break;
				}
				}
				
			} catch (StaleElementReferenceException e) {

			}
		}
		return keys;

	}
	public void swipeUp() {
		utils.swipeUp();
	}
	
	public void swipedown() {
		utils.swipeDown();

	}
	
	public void scrolByText() {
		utils.scrollToElementByText("Top rated");
	}
	
	public void clickRating() {
		utils.click(ratings);
	}
	public void EnterBusinessName(String string) {
		utils.sendKeys(businessName,string);

	}
	
	public void clickArrow() {
	utils.click(arrow);

	}
	public void verifybusiness() {
		utils.isDisplayed(testBuisness);

	}
	public void clickShareBtn() {
		utils.click(shareButton);
	}
	
	public boolean verifysharetext() {
		return utils.isDisplayed(sharingText);

	}
	public void clickFavouriteIcon() {
	utils.click(favouriteIcon);
	}
     public void clickSaved() {
		utils.click(saved);

	}
     
     public int VerifySavedplaces() {
		return utils.getSize(savedPlaces);
	
	}
}
