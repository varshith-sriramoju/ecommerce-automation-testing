package com.ecomm.tests;

import com.ecomm.pages.InventoryPage;
import com.ecomm.pages.LoginPage;
import com.ecomm.utils.ScreenshotUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class E2ECheckoutTest extends BaseTest {

    @Test
    public void addToCartAndVerify() {
        try {
            LoginPage lp = new LoginPage(driver);
            lp.enterUsername("standard_user");
            lp.enterPassword("secret_sauce");
            lp.clickLogin();

            InventoryPage ip = new InventoryPage(driver);
            int items = ip.countItems();
            Assertions.assertTrue(items > 0, "No inventory items found");
            ip.addFirstItemToCart();
            ip.goToCart();
            Assertions.assertTrue(driver.getCurrentUrl().contains("cart"), "Expected to be on cart page");
        } catch (Exception e) {
            byte[] scr = ScreenshotUtil.takeScreenshot(driver);
            saveScreenshot(scr);
            throw e;
        }
    }
}
