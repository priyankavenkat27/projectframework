package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class APItestingpage {
    WebDriver driver;

    // Locators
    By apiLink = By.linkText("API Testing");
    By header = By.xpath("//b[contains(text(),'API List for practice')]");

    // Constructor
    public APItestingpage (WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickApiTestingLink() {
        driver.findElement(apiLink).click();
    }

    public String getHeaderText() {
        return driver.findElement(header).getText();
    }
}
