package com.stepDefintion;

import org.testng.Assert;

import com.DriverFactory.DriverManager;
import com.pages.HomePage;
import com.pages.ProfilePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProfilePageStep {
	
	ProfilePage page = new ProfilePage(DriverManager.getDriver());
	
	@Given("the user tap on explore business")
	public void the_user_tap_on_explore_business() {
	   page.clickExploreBusiness();
	}
	@When("the user shold be verify the explore business page")
	public void the_user_shold_be_verify_the_explore_business_page() {
	  Assert.assertTrue(page.verifyExplorePage(), "The ExploreBusiness page is not displayed");
	}
	@When("the user tap on saved places in the customer panel")
	public void the_user_tap_on_saved_places_in_the_customer_panel() {
	    page.clickSavedPlaces();
	}
	@When("thr user should be verify the saved places page")
	public void thr_user_should_be_verify_the_saved_places_page() {
		 Assert.assertTrue(page.verifySavedplaces(), "The savedPlaces page is not displayed");
	}
	@When("the user tap on notification in the customer panel")
	public void the_user_tap_on_notification_in_the_customer_panel() {
	    page.clickMyenquires();
	}
	@When("the user should be verify the notification page")
	public void the_user_should_be_verify_the_notification_page() {
		 Assert.assertTrue(page.verifyNotification(), "The SavedPlaces page is not displayed");
	}
	@When("the user tap on My reviews in the customer panel")
	public void the_user_tap_on_my_reviews_in_the_customer_panel() {
	   page.clickMyReviews();
	}
	@Then("the user should be verify the My reviews page")
	public void the_user_should_be_verify_the_my_reviews_page() {
		 Assert.assertTrue(page.verifyReviews(), "The Reviews page is not displayed");
	}



}
