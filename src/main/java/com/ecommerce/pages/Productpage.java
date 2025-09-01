package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Productpage {
    WebDriver driver;

    // Locators
    By productsLink = By.linkText("Products");
    By searchBox = By.id("search_product");
    By searchBtn = By.id("submit_search");
    By productName = By.xpath("//div[@class='productinfo text-center']/p");

    // Constructor
    public Productpage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickProductsLink() {
        driver.findElement(productsLink).click();
    }

    public void searchProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchBtn).click();
    }

    public String getFirstProductName() {
        return driver.findElement(productName).getText();
    }
}
