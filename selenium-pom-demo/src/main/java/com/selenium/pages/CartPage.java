package com.selenium.pages;

import com.selenium.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {

    private final By pageTitle = By.className("title");
    private final By itemNames = By.className("inventory_item_name");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public List<String> getItemNames() {
        List<WebElement> elements = driver.findElements(itemNames);
        return elements.stream().map(WebElement::getText).collect(Collectors.toList());
    }
}
