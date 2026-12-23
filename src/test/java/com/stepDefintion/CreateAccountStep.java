package com.stepDefintion;

import org.testng.Assert;

import com.DriverFactory.DriverManager;
import com.pages.CreateAccountPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CreateAccountStep {
	CreateAccountPage page = new CreateAccountPage(DriverManager.getDriver());

	@Given("the user click on sign in button")
	public void the_user_click_on_sign_in_button() {
		page.clickSignIn();
	}

	@When("the user click on create account button")
	public void the_user_click_on_create_account_button() {
		page.clickCreateAccountBtn();
	}

	@When("the user click on customer button")
	public void the_user_click_on_customer_button() {
		page.clickCustomerIcon();
	}

	@When("the user enter name {string}")
	public void the_user_enter_name(String string) {
		page.userName(string);
	}

	@When("the user enter email {string}")
	public void the_user_enter_email(String string) {
		page.enteremail(string);
	}

	@When("the user Enter password {string}")
	public void the_user_enter_password(String string) {
		page.enterPassword(string);

	}

	@When("the user click on register button")
	public void the_user_click_on_register_button() {
		page.scrollRegister();
		page.clickRegister();
	}

	@Then("the user should be verify the registerAccount")
	public void the_user_should_be_verify_the_register_account() {
		Assert.assertTrue(page.registerSuccessDisplayed(), "The register Account is Not created");
	}

	@Given("the user click on  sign in btn")
	public void the_user_click_on_sign_in_btn() {
         page.clickSignIn();
	}

	@When("the user click on create account btn")
	public void the_user_click_on_create_account_btn() {
         page.clickCreateAccountBtn();
	}

	@When("the user click on Busines btn")
	public void the_user_click_on_busines_btn() {
        page.clickBusinessIcon();
	}

	@When("the user enter UserName {string}")
	public void the_user_enter_user_name(String string) {
          page.userName(string);
	}

	@When("the user enter Emailaddress {string}")
	public void the_user_enter_emailaddress(String string) {
           page.enteremail(string);
	}

	@When("the user Enter PasswordAddress {string}")
	public void the_user_enter_password_address(String string) {
       page.enterPassword(string);
	}

	@When("the user click on register btn")
	public void the_user_click_on_register_btn() {
		page.scrollRegister();
          page.clickRegister();
	}

	@Then("the user should be verify the Business register Account")
	public void the_user_should_be_verify_the_business_register_account() {
		Assert.assertTrue(page.registerSuccessDisplayed(), "The register Account is Not created");
	}

}
