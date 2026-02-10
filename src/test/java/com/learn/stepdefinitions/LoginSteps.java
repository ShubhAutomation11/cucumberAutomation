package com.learn.stepdefinitions;

import com.learn.util.DriverFactory;

import Pom.pages.LoginPage;
import Pom.pages.SauceDemoLogin;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import src.learn.util.ConfigReader;

public class LoginSteps {
	SauceDemoLogin loginPage;
	@Given("user is on login page")
	public void user_on_login_page() {
		loginPage = new SauceDemoLogin(DriverFactory.getDriver());
		
	}

	@When("user enters valid credentials")
	public void login() {
		String user =ConfigReader.getProperty("userNameSauce");
		String password = ConfigReader.getProperty("passwordSauce");
		System.out.println(user);
		System.out.println(password);
		loginPage.enterUser(user);
		loginPage.enterPassword(password);
		loginPage.clickSignIn();
	}

	@Then("home page should be displayed")
	public void verify_home() {
		// Assert.assertTrue(loginPage.isHomePageDisplayed());
	}
}
