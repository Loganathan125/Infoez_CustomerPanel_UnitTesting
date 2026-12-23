package com.stepDefintion;

import java.util.LinkedHashSet;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.DriverFactory.DriverManager;
import com.pages.SearchPage;

import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchFunctionalityStep {

	SearchPage page = new SearchPage(DriverManager.getDriver());

	@Given("the admin tap on bottom search icon")
	public void the_admin_tap_on_bottom_search_icon() {
		page.clickSearchIcon();
	}

	@When("the admin open the business from search result")
	public void the_admin_open_the_business_from_search_result() {
		page.clickBusinessCard();
	}

	@When("the admin tap on {string} action button")
	public void the_admin_tap_on_action_button(String string) {
		page.tapOnAction(string);
	}

	@Then("the admin verify {string} action")
	public void the_admin_verify_action(String action) {
		AndroidDriver driver = (AndroidDriver) DriverManager.getDriver();
		String pkg = driver.getCurrentPackage();
		switch (action.toLowerCase()) {
		case "Call":
			Assert.assertTrue(pkg.contains("dialer") || pkg.contains("contacts") || pkg.contains("incallui"),
					"Dialer Not Opened,current package: " + pkg);
			page.navigateBack();
			page.navigateBack();
			page.navigateBack();

			break;

		case "WhatsApp":
			Assert.assertTrue(page.verifyWatsApp(), "WelCome Screen Not Displayed");
			page.navigateBack();
			page.navigateBack();
			break;

		case "Directions":

			try {
				Assert.assertFalse(pkg.toLowerCase().contains("maps") || page.verifyLocation(),
						"Maps not opened,Current package: " + pkg);
			} finally {
				try {
					page.verifyLocation();
				} catch (Exception e) {

				}
				driver.activateApp("com.infoez.app");
				page.navigateBack();
			}

			break;
		case "Enquire":
			page.EnterEnquiry();
			page.clickSendEnquiry();

		}
	}

	@Given("the admin tap on share button")
	public void the_admin_tap_on_share_button() {
		page.clickSearchIcon();
		page.clickBusinessCard();
		page.clickShareBtn();

	}

	@Then("the admin should be validate the share button")
	public void the_admin_should_be_validate_the_share_button() {

		Assert.assertTrue(page.verifysharetext(), "Sharing text is not visiable");
		page.navigateBack();
	}

	@When("the admin tap on favorite icon in the business details page")
	public void the_admin_tap_on_favorite_icon_in_the_business_details_page() {
		page.clickFavouriteIcon();
		page.navigateBack();
	}

	@When("the admin tap on saved button")
	public void the_admin_tap_on_saved_button() {
		page.clickSaved();
	}

	@Then("the admin should be validate the favourite list")
	public void the_admin_should_be_validate_the_favourite_list() {
		int count = page.VerifySavedplaces();
		System.out.println("TotalCount: " + count);
		Assert.assertTrue(count >= 1, "Expected More than 1" + count);
	}

	@When("the admin tap on bottom search bar")
	public void the_admin_tap_on_bottom_search_bar() {
		page.clickSearchIcon();
	}

	@When("the admin tap on Filters in search module")
	public void the_admin_tap_on_filters_in_search_module() {
		page.clickFilter();
	}

	@When("the admin select {string} in filter section")
	public void the_admin_select_in_filter_section(String string) {
		page.clickTopRated();
	}

	@When("the admin tap show result button")
	public void the_admin_tap_show_result_button() {
		page.clickResult();
	}

	@Then("the admin validates the places for applied filter")
	public void the_admin_validates_the_places_for_applied_filter() throws InterruptedException {
		int headerCount = page.getPlacesFoundCount();
		System.out.println("HeaderCount: " + headerCount);

		Set<String> allPlaces = new LinkedHashSet<>();
		int noNew = 0;

		while (noNew < 2 && allPlaces.size() < headerCount) {
			int before = allPlaces.size();
			allPlaces.addAll(page.getVisiableCardKeys());
			noNew = (allPlaces.size() == before) ? noNew + 1 : 0;
			page.swipedown();

		}

		System.out.println("Listed Count: " + allPlaces.size());
		System.out.print(allPlaces);
		Assert.assertEquals(allPlaces.size(), headerCount, "Places found Header Count and Listed cards MisMatch");
	}

	@When("the admin tap filters in search Module")
	public void the_admin_tap_filters_in_search_module() {
		page.clickSearchIcon();
		page.clickFilter();
	}

	@When("the admin select {string} in the filter section")
	public void the_admin_select_in_the_filter_section(String string) {
		page.clickRating();
	}

	@When("the admin click show result button")
	public void the_admin_click_show_result_button() {
		page.clickResult();
	}

	@Then("the admin validates the places for the applied filter")
	public void the_admin_validates_the_places_for_the_applied_filter() {
		int headerCount = page.getPlacesFoundCount();
		System.out.println("HeaderCount: " + headerCount);

		Set<String> allPlaces = new LinkedHashSet<>();
		int noNew = 0;

		while (noNew < 2 && allPlaces.size() < headerCount) {
			int before = allPlaces.size();
			allPlaces.addAll(page.getVisiableCardKeys());
			noNew = (allPlaces.size() == before) ? noNew + 1 : 0;
			page.swipedown();

		}

		System.out.println("Listed Count: " + allPlaces.size());
		System.out.print(allPlaces);
		Assert.assertEquals(allPlaces.size(), headerCount, "Places found Header Count and Listed cards MisMatch");
	}

	@When("the user enter valid business name {string}")
	public void the_user_enter_valid_business_name(String string) {
		page.clickSearchIcon();
		page.EnterBusinessName(string);
	}

	@When("the user tap on search arrow")
	public void the_user_tap_on_search_arrow() {
		page.clickArrow();
	}

	@Then("the user shoud be validate the business")
	public void the_user_shoud_be_validate_the_business() {
		page.verifybusiness();
	}

}
