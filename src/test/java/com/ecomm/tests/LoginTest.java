package com.ecomm.tests;

import com.ecomm.pages.LoginPage;
import com.ecomm.utils.ScreenshotUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {
        try {
            LoginPage lp = new LoginPage(driver);
            lp.enterUsername("standard_user");
            lp.enterPassword("secret_sauce");
            lp.clickLogin();
            Assertions.assertTrue(driver.getCurrentUrl().contains("inventory"), "Expected to be on inventory page after login");
        } catch (Exception e) {
            byte[] scr = ScreenshotUtil.takeScreenshot(driver);
            saveScreenshot(scr);
            throw e;
        }
    }

    @Test
    public void invalidLogin() {
        try {
            LoginPage lp = new LoginPage(driver);
            lp.enterUsername("invalid_user");
            lp.enterPassword("wrong_pass");
            lp.clickLogin();
            Assertions.assertTrue(driver.getPageSource().contains("Epic sadface"), "Expected error message for invalid login");
        } catch (Exception e) {
            byte[] scr = ScreenshotUtil.takeScreenshot(driver);
            saveScreenshot(scr);
            throw e;
        }
    }
}
