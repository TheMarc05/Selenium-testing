package com.summerpractice.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;
import java.time.Duration;
public abstract class BasePage {
    protected WebDriver driver;
    protected static WebDriverWait wait;
    protected String pageUrl;
    protected String baseUrl;

    @Parameters("baseUrl")
    public BasePage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void openWithBaseUrl(String url) {
        driver.get(baseUrl + url);
    }
    protected BasePage open() {
        openWithBaseUrl(this.pageUrl);
        return this;
    }
}
