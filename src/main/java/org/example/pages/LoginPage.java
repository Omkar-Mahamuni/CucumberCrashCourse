package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    private static WebDriver driver;

    //By Locators
    private By emailInputLocator = By.name("email");
    private By passwordInputLocator = By.xpath("//input[@type='password']");
    private By LoginButtonLocator = By.xpath("//input[@type='submit']");
    private By forgottenPasswordLinkLocator = By.linkText("Forgotten Password");
    private static By LogoutLinkLocator = By.linkText("Logout");

    //Constructor
    public LoginPage(WebDriver driver) {
        this.driver =driver;
    }

    //page Methods/Actions
    public void enterEmail(String email) {
        WebElement emailInput = driver.findElement(emailInputLocator);
        emailInput.sendKeys(email);
    }

    public void enterPassword(String Password) {
        WebElement passwordInput = driver.findElement(passwordInputLocator);
        passwordInput.sendKeys(Password);
    }

    public void ClickLoginButton() {
        WebElement loginButton = driver.findElement(LoginButtonLocator);
        loginButton.click();
    }

    public void clickForgotPasswordLink() {
        WebElement ForgotPasswordLink = driver.findElement(forgottenPasswordLinkLocator);
        ForgotPasswordLink.click();
    }

    public static boolean CheckLogoutLink() {
        return driver.findElement(LogoutLinkLocator).isDisplayed();
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        ClickLoginButton();
    }

    public String getForgotPwdPageURL() {
        String ForgotPasswordPageURL = driver.getCurrentUrl();
        return ForgotPasswordPageURL;
    }
}
