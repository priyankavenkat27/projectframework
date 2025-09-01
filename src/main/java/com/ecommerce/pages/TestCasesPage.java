package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TestCasesPage {
    WebDriver driver;

    // Locators
    By testCasesLink = By.linkText("Test Cases");
    By header = By.xpath("//b[contains(text(),'Test Cases')]");

    // Constructor
    public TestCasesPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickTestCasesLink() {
        driver.findElement(testCasesLink).click();
    }

    public String getHeaderText() {
        return driver.findElement(header).getText();
    }
}
