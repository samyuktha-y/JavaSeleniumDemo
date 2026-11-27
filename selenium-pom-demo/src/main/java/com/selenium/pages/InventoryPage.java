package com.selenium.pages;

import com.selenium.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    private final By pageTitle      = By.className("title");
    private final By inventoryItems = By.className("inventory_item");
    private final By backpackAddBtn = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartBadge      = By.className("shopping_cart_badge");
    private final By cartIcon       = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getItemCount() {
        return driver.findElements(inventoryItems).size();
    }

    public InventoryPage addBackpackToCart() {
        click(backpackAddBtn);
        return this;
    }

    public String getCartCount() {
        return getText(cartBadge);
    }

    public CartPage goToCart() {
        click(cartIcon);
        return new CartPage(driver);
    }
}
