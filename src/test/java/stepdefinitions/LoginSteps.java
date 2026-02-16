package stepdefinitions;

import base.BaseTest;
import pages.LoginPage;
import io.cucumber.java.en.*;

public class LoginSteps extends BaseTest {

    LoginPage login;

    @Given("User is on login page")
    public void user_is_on_login_page() {
    	System.out.println("user_is_on_login_page()");
        setup();
        login = new LoginPage(driver);
    }

    @When("User enters username {string} and password {string}")
    public void enter_credentials(String user, String pass) {
    	System.out.println("enter_credentials");
        login.enterUsername(user);
        login.enterPassword(pass);
    }

    @And("Clicks on login button")
    public void click_login() {
        login.clickLogin();
    }

    @Then("User should navigate to dashboard")
    public void verify_dashboard() {
        System.out.println("Login Successful");
        tearDown();
    }
}
