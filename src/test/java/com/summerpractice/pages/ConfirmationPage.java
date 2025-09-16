package com.summerpractice.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class ConfirmationPage extends BasePage {
    @FindBy(xpath = "//*[@id=\"loop-container\"]/div/article/div[2]/p[1]/strong")
    private WebElement welcomeMessage;

    @FindBy(xpath = "//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")
    private WebElement logoutButton;



    private String url;

    public ConfirmationPage(WebDriver driver, String baseUrl){
        super(driver, baseUrl);
    }

    public ConfirmationPage checkTheLogin(){
        url = driver.getCurrentUrl();
        Assert.assertEquals(url, baseUrl+"logged-in-successfully");
        Assert.assertTrue(welcomeMessage.getText().contains("congratulations".toLowerCase()) || welcomeMessage.getText().contains("successfully logged in".toLowerCase()));
        logoutButton.isDisplayed();
        return this;
    }
}
