package stepDefinitions;

import Pages.LoginPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import util.DriverFactory;

public class LoginPagesStepDefinitions {
    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);


    @Given("User at home page")
    public void userAtHomePage() {
        loginPage.userAtHomePage();

    }

    @When("click login button")
    public void clickLoginButton() {
        loginPage.clickLoginButton();

    }

    @Then("Check {string} message about username")
    public void checkMessageAboutUsername(String username) {
        loginPage.checkMessageAboutUsername(username);
    }

    @Then("Check {string} message about password")
    public void checkMessageAboutPassword(String password) {
        loginPage.checkMessageAboutPassword(password);
    }

    @When("username for {string} field")
    public void usernameForField(String username) {
        loginPage.usernameForField(username);
    }

    @When("password for {string} field")
    public void passwordForField(String password) {
        loginPage.passwordForField(password);
    }

    @Then("Check {string} message about login")
    public void checkMessageAboutLogin(String arg0) {
        loginPage.checkMessageAboutLogin();
    }

    @When("correct username for {string} field")
    public void correctUsernameForField(String correctusername) {
        loginPage.correctUsernameForField(correctusername);
    }


    @When("click Myınfo")
    public void clickMyınfo() {
        loginPage.clickMyınfo();
    }

    @When("change name {string} field")
    public void changeNameField(String arg0) {
        loginPage.changeNameField();
    }

    @When("change lastname {string} field")
    public void changeLastnameField(String arg0) {
        loginPage.changeLastnameField();
    }

    @When("change gender")
    public void changeGender() {
        loginPage.changeGender();
    }

    @When("click save button")
    public void clickSaveButton() {
        loginPage.clickSaveButton();
    }
}
