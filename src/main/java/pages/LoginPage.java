package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.Log;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;



    @FindBy(id="username")
    WebElement usernameField;
    @FindBy(id="password")
    WebElement passwordField;
    @FindBy(css="button[type='submit']")
    WebElement signInButton;
    @FindBy(xpath="//h4[normalize-space()='Dashboard']")
    WebElement textDashboard;



    public LoginPage(WebDriver driver){
         this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver,this);
    }
    public void enterUsername (String username){
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword (String password){
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    public void clickSignIn (){
        Log.info("Clicking login button..");
        signInButton.click();
    }
    public boolean isDashboardDisplayed() {

        try {

            wait.until(ExpectedConditions.visibilityOf(textDashboard));
            return textDashboard.isDisplayed();

        } catch (Exception e) {
            Log.error("Dashboard is not displayed");
            return false;
        }
    }
}
