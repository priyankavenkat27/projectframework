package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {

    WebDriver driver;

    // 🔹 Locators
    By loginEmail = By.xpath("//form[@action='/login']/input[@name='email']");
    By loginPassword = By.xpath("//form[@action='/login']/input[@name='password']");
    By loginButton = By.xpath("//form[@action='/login']//button");

    // 🔹 Constructor
    public Loginpage(WebDriver driver) {
        this.driver = driver;
    }


	// 🔹 Actions
    public void enterLoginEmail(String email) {
        driver.findElement(loginEmail).sendKeys(email);
    }

    public void enterLoginPassword(String password) {
        driver.findElement(loginPassword).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }
}
