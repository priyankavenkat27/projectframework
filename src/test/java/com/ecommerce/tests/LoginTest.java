package com.ecommerce.tests;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.Loginpage;
import com.ecommerce.utilities.excelutilities;
import com.ecommerce.utilities.screenshotutilities;

public class LoginTest extends BaseTest {
    
    static String projectPath = System.getProperty("user.dir");

    @Test(dataProvider = "loginData")
    public void verifyLogin(String username, String password) throws IOException {
        
        driver.get(config.getProperty("baseUrl") + "/login");
        test = extent.createTest("Login test with user: " + username);

        Loginpage loginPage = new Loginpage(driver);
        loginPage.enterLoginEmail(username);
        loginPage.enterLoginPassword(password);
        loginPage.clickLoginButton();

        // Dashboard validation (dummy check, adjust according to site element)
        if (driver.getPageSource().contains("Logged in as")) {
            test.pass("Login successful for user: " + username);
        } else {
            test.fail("Login failed for user: " + username)
                .addScreenCaptureFromPath(screenshotutilities.capturescreen(driver, "VerifyLogin"));
        }

        // Title check
        if (driver.getTitle().contains("Automation Exercise")) {
            test.pass("Title matched after login");
        } else {
            test.fail("Title not matched")
                .addScreenCaptureFromPath(screenshotutilities.capturescreen(driver, "VerifyTitle"));
        }
    }

    @DataProvider
    public Object[][] loginData() throws IOException {
        return excelutilities.getdata(
            projectPath + "\\TestData.xlsx", "LoginData");
    }
}
