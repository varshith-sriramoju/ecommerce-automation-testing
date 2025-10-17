package com.ecomm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    private By inventoryItems = By.cssSelector(".inventory_item");
    private By addToCartButtons = By.cssSelector("button.btn_inventory");
    private By cartLink = By.cssSelector("a.shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public int countItems() { return driver.findElements(inventoryItems).size(); }

    public void addFirstItemToCart() {
        List<WebElement> buttons = driver.findElements(addToCartButtons);
        if (!buttons.isEmpty()) buttons.get(0).click();
    }

    public void goToCart() { driver.findElement(cartLink).click(); }
}
