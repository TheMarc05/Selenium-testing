package com.summerpractice.tests;

import com.summerpractice.annotations.JsonSource;
import com.summerpractice.data.JsonDataProvider;
import com.summerpractice.models.Credentials;
import com.summerpractice.pages.LoginPage;
import org.testng.annotations.Test;

public class Login extends BaseTest{
    @Test(dataProvider = "jsonData", dataProviderClass = JsonDataProvider.class)
    @JsonSource(file = "credentials.json", id = "user1", type = Credentials.class)
    public void PositiveLoginTest(Credentials credentials){
        new LoginPage(driver, baseUrl).open().login(credentials).checkTheLogin();
    }
}
