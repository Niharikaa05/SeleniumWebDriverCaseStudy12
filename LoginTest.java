package com.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Helper.BaseClass;
import com.Pages.DashboardPage;
import com.Pages.LoginPage;

public class LoginTest extends BaseClass {

    @Test
    public void verifyLogin() throws Exception {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("Admin", "admin123");

        Thread.sleep(3000);

        DashboardPage dashboard = new DashboardPage(driver);

        String actualTitle = dashboard.getTitle();

        Assert.assertTrue(actualTitle.contains("OrangeHRM"));

        System.out.println("Login Successful");
    }
}