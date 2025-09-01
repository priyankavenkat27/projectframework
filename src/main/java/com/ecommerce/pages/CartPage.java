package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;

    // Locators
    By cartLink = By.linkText("Cart");
    By proceedToCheckoutBtn = By.xpath("//a[contains(text(),'Proceed To Checkout')]");
    By cartItems = By.xpath("//tr[contains(@id,'product')]");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickCartLink() {
        driver.findElement(cartLink).click();
    }

    public int getCartItemsCount() {
        return driver.findElements(cartItems).size();
    }

    public void clickProceedToCheckout() {
        driver.findElement(proceedToCheckoutBtn).click();
    }
}
