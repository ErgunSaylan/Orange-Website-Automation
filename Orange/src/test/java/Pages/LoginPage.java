package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    util.ElementHelper elementHelper;
    WebDriverWait wait;

    By lgnBttn = By.cssSelector("button[type='submit']");
    By errorUsername = By.cssSelector("body > div:nth-child(3) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(3) > form:nth-child(2) > div:nth-child(2) > div:nth-child(1) > span:nth-child(3)");
    By errorPaswword = By.cssSelector("body > div:nth-child(3) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(3) > form:nth-child(2) > div:nth-child(3) > div:nth-child(1) > span:nth-child(3)");
    By usernameBox =By.name("username");
    By passwordBox =By.xpath("//input[@placeholder='Password']");
    By errorLogin =By.cssSelector(".oxd-text.oxd-text--p.oxd-alert-content-text");
    By info =By.cssSelector("body > div:nth-child(3) > div:nth-child(1) > div:nth-child(1) > aside:nth-child(1) > nav:nth-child(1) > div:nth-child(2) > ul:nth-child(2) > li:nth-child(6) > a:nth-child(1)");
    By nameBox =By.cssSelector("input[placeholder='First Name']");
    By lnameBox = By.cssSelector("input[placeholder='Last Name']");
    By gender = By.cssSelector("body > div:nth-child(3) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > form:nth-child(3) > div:nth-child(5) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > label:nth-child(1) > span:nth-child(2)");
    By save = By.cssSelector("div[class='oxd-input-group'] div:nth-child(1) div:nth-child(2) div:nth-child(1) label:nth-child(1)");
    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.elementHelper = new util.ElementHelper(driver);
    }

    public void userAtHomePage() {
        driver.get("https://opensource-demo.orangehrmlive.com/");
    }

    public void clickLoginButton() {
        driver.findElement(lgnBttn).click();
    }

    public void checkMessageAboutUsername(String username) {
        elementHelper.checkVisible(errorUsername);
    }

    public void checkMessageAboutPassword(String password) {
        elementHelper.checkVisible(errorPaswword);
    }

    public void usernameForField(String username) {
        driver.findElement(usernameBox).click();
        elementHelper.sendKey(usernameBox,"abc");
    }

    public void passwordForField(String password) {
        driver.findElement(passwordBox).click();
        elementHelper.sendKey(passwordBox, "admin123");
    }

    public void checkMessageAboutLogin() {
        elementHelper.checkVisible(errorLogin);
    }

    public void correctUsernameForField(String correctusername) {
        driver.findElement(usernameBox).click();
        elementHelper.sendKey(usernameBox,"Admin");
    }



    public void clickMyınfo() {
        driver.findElement(info).click();
    }

    public void changeNameField() {
        driver.findElement(nameBox).click();
        driver.findElement(nameBox).sendKeys(Keys.chord(Keys.CONTROL, "a"));
        driver.findElement(nameBox).sendKeys(Keys.DELETE);
        elementHelper.sendKey(nameBox,"james");
    }

    public void changeLastnameField() {
        driver.findElement(lnameBox).click();
        driver.findElement(lnameBox).sendKeys(Keys.chord(Keys.CONTROL, "a"));
        driver.findElement(lnameBox).sendKeys(Keys.DELETE);
        elementHelper.sendKey(lnameBox, "ocean");
        JavascriptExecutor jsx =(JavascriptExecutor) driver;
        jsx.executeScript("window.scrollBy(0,250)","");
    }

    public void changeGender() {
        driver.findElement(gender).click();
    }

    public void clickSaveButton() {
        driver.findElement(save).click();
        driver.navigate().refresh();

    }
}
