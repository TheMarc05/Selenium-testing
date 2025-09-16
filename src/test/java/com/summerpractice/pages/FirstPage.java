package com.summerpractice.pages;

import org.openqa.selenium.WebDriver;

public class FirstPage extends BasePage{

    public FirstPage(WebDriver driver, String baseUrl){
        super(driver, baseUrl);
        this.pageUrl = "/practice-test/login";
    }

    public FirstPage open() {
        super.open();
        return this;

    }


}