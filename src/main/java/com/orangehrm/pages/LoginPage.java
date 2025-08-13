package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

import com.orangehrm.utils.ScreenshotUtil;

public class LoginPage {

    private WebDriver driver;

    // ===== Web Elements =====
    private By usernameInput = By.name("username");
    private By passwordInput = By.name("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By errorMessage = By.xpath("//p[text()='Invalid credentials']");
    private By logoutButton = By.linkText("Logout");
    private By usericon = By.xpath("//span[@class='oxd-userdropdown-tab']/i");

    // ===== Constructor =====
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // ===== Actions =====
    public void enterUsername(String username) {
        driver.findElement(usernameInput).clear();
        driver.findElement(usernameInput).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void login(String username, String password) {
    	System.out.println("entering to login");
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public boolean isErrorVisible() {
    	try {
            return driver.findElement(errorMessage).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;  // means login is likely successful
        }
    }
    
    public void logout() {
    	driver.findElement(usericon).click();
    	driver.findElement(logoutButton).click();
    }
}
