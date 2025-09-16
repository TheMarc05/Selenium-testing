package com.summerpractice.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.summerpractice.models.Credentials;
import javax.security.auth.callback.ConfirmationCallback;

public class LoginPage extends BasePage {
    @FindBy(id="username")
    private WebElement usernameField;
    @FindBy(id="password")
    private WebElement passwordField;
    @FindBy(id="submit")
    private WebElement submitButton;



    public LoginPage(WebDriver driver, String baseUrl){
        super(driver, baseUrl);
        this.pageUrl = "/practice-test-login";
    }

    public LoginPage open() {
        super.open();
        return this;
    }

    public ConfirmationPage login(Credentials credentials){
        usernameField.sendKeys(credentials.getUsername());
        passwordField.sendKeys(credentials.getPassword());
        submitButton.click();
        return new ConfirmationPage(driver, baseUrl);
    }
}
