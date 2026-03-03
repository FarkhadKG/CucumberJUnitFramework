package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.DashboardPage;
import pages.LoginPage;
import utils.BaseUI;
import utils.ConfigurationsReader;
import utils.Driver;


public class LoginSteps extends BaseUI {

    WebDriver driver;
    LoginPage loginPage;
    DashboardPage dashboardPage;

    @Given("user goes to sign in page")
    public void user_goes_to_sign_in_page() {
        driver = Driver.getDriver();
        loginPage = new LoginPage();
        dashboardPage = new DashboardPage();
        driver.get(ConfigurationsReader.getProperty("loginUrl"));

    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {
        waitAndSendKeys(loginPage.email, username);

    }

    @When("user enters password {string}")
    public void user_enters_password(String password) {
        waitAndSendKeys(loginPage.password, password);

    }
    @When("user clicks on sign in button")
    public void user_clicks_on_sign_in_button() {
        waitAndClick(loginPage.signInButton);

    }
    @Then("verify user signed in successfully")
    public void verify_user_signed_in_successfully() {
        waitUntilVisible(20,dashboardPage.welcomeSign);
        Assertions.assertTrue(dashboardPage.welcomeSign.isDisplayed());
        waitAndClick(dashboardPage.logoutButton);

    }


}
