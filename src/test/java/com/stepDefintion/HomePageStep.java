package com.stepDefintion;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;

import com.DriverFactory.DriverManager;
import com.pages.CreateAccountPage;
import com.pages.HomePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStep {

	HomePage page = new HomePage(DriverManager.getDriver());

	@Given("the user tap on location field")
	public void the_user_tap_on_location_field() {
		page.clickocationField();
	}

	@When("the user choosyour city popup should be displayed")
	public void the_user_choosyour_city_popup_should_be_displayed() {
		Assert.assertTrue(page.verifypopup(), "The City Popup is not Displayed");
	}

	@When("the user select city {string} from  list")
	public void the_user_select_city_from_list(String string) {
		page.enterCity(string);
		page.clickchennai();
	}

	@Then("the Home page should be display location {string}")
	public void the_home_page_should_be_display_location(String string) {
		page.locationDisplayed();
	}

	@Then("the admin tap on lodation field")
	public void the_admin_tap_on_lodation_field() {
		page.clickocationField();
	}

	@Then("the amin tap on use my current location")
	public void the_amin_tap_on_use_my_current_location() {
		page.useMyCurrentLocation();
	}

	@Then("the admin tap on this time option")
	public void the_admin_tap_on_this_time_option() {
		page.onlyThisTime();
		page.turnOn();
		page.closeIcon();
	}

	@Then("the admin tap near me option")
	public void the_admin_tap_near_me_option() {
		page.nearMe();
	}

	@Then("the Nearby business should be displayed")
	public void the_nearby_business_should_be_displayed() {
		Assert.assertTrue(page.explorebusiness(), "Near Me Location Is Not Displayed");
	}

	@Given("the admin enter a value {string}")
	public void the_admin_enter_a_value(String string) {
		page.searchField(string);
	}

	@When("the admin tap search bar")
	public void the_admin_tap_search_bar() {
		page.tapField();
		Assert.assertTrue(page.testBusiness(), "The Business is not displayed");

	}

	@When("the users select Gym&Fitness category")
	public void the_users_select_gym_fitness_category() {
		page.clickexplore();
	}

	@When("the Explore businesses page should be displayed")
	public void the_explore_businesses_page_should_be_displayed() {
		Assert.assertTrue(page.explorebusiness(), "The explore Business is not displayed");
		page.navigateBack();
	}

	@When("the admin tap see all")
	public void the_admin_tap_see_all() {
		page.clickSeeAll();
		Assert.assertTrue(page.explorebusiness(), "The explore Business is not displayed ");
		page.navigateBack();

	}

	@Then("the admin tap view all")
	public void the_admin_tap_view_all() {
		page.clickViewAll();
		Assert.assertTrue(page.explorebusiness(), "The explore Business is not displayed");
		page.navigateBack();
	}

	@When("the admin tap on control center card")
	public void the_admin_tap_on_control_center_card() {
		page.scrollControlCenter();
		page.clickControlCenter();
	}

	@Then("the admin validate the control center page")
	public void the_admin_validate_the_control_center_page() {
		Assert.assertTrue(page.verifyControlcenter(), "The Control Center is not displayed");
	}
	
	@When("the user tap on local business")
	public void the_user_tap_on_local_business() {
		page.ScrollLocalBusiness();
	   page.clickLocalbusiness();
	}

	@Then("the user should be verify the profile page")
	public void the_user_should_be_verify_the_profile_page() {
	   page.verifyProfilePage();
	}


}
