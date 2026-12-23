package com.stepDefintion;

import java.sql.DriverManager;



import com.pages.LoginPage;
import com.pages.ProfilePage;


import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LogoutStep  {

	com.pages.LogoutPages page=new com.pages.LogoutPages(com.DriverFactory.DriverManager.getDriver());

	@Given("the admin tap on profile")
	public void the_admin_tap_on_profile() {
		page.clickProfile();
	}

	@When("the admin tap logout button")
	public void the_admin_tap_logout_button() {
	page.clicklogout();
	}

	@Then("the admin validate the logout")
	public void the_admin_validate_the_logout() {
	page.clickRegister();
	}

}
