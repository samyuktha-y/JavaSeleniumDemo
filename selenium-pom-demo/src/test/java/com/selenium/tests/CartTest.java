package com.selenium.tests;

import com.selenium.base.BaseTest;
import com.selenium.pages.CartPage;
import com.selenium.pages.InventoryPage;
import com.selenium.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void addedItemAppearsInCart() {
        InventoryPage inventoryPage = new LoginPage(driver).loginAs("standard_user", "secret_sauce");

        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartCount(), "1");

        CartPage cartPage = inventoryPage.goToCart();
        Assert.assertEquals(cartPage.getPageTitle(), "Your Cart");
        Assert.assertTrue(cartPage.getItemNames().contains("Sauce Labs Backpack"));
    }
}
