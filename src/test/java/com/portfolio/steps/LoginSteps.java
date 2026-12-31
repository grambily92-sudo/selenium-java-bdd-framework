package com.portfolio.steps;

import com.portfolio.driver.DriverFactory;
import com.portfolio.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {
    private LoginPage loginpage;

    @Given("the user is on the login page")
        public void onLoginPage(){
            loginpage=new LoginPage(DriverFactory.get());
            loginpage.open();
        }

    @When("the user logs in as {string} with password {string}")
        public void logIn(String user,String password){
            loginpage.login(user,password);
    }

    @Then("the {string} page is displayed")
        public void pageDisplayed(String title){
        assertEquals(title,loginpage.pageTitle());
    }

    @Then("the error {string} is displayed")
        public void errorDisplayed(String message){
        assertTrue(loginpage.errorMessage().contains(message));
    }

}
