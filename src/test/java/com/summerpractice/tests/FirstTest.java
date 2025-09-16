package com.summerpractice.tests;


import com.summerpractice.pages.FirstPage;
import org.testng.annotations.Test;

public class FirstTest extends BaseTest{

    @Test
    public void Test01(){
        new FirstPage(driver, baseUrl)
                .open();
    }
}