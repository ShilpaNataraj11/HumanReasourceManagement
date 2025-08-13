package com.orangehrm.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminPage {
	private WebDriver driver;
	
	//locators for dashboard menu and usename
	private By menu = By.xpath("//ul[@class='oxd-main-menu']/li");
	private By username = By.xpath("//div[@class='oxd-form-row']/div/div/div/div[2]/input");
	private By searchButton = By.cssSelector("[type='submit']");
	private By recordAdminRow = By.cssSelector("[role='row']");
	
	//locators for userRole dropdown and options
	private By userRoleDropdown = By.xpath("//label[text()='User Role']/following::div[@class='oxd-select-wrapper'][1]");
	private By roleAdminOption = By.xpath("//div[@role='listbox']//span[text()='Admin']");
	private By resultRows = By.xpath("//div[@role='row' and contains(@class,'oxd-table-row')]");
	
	// Locators for status dropdown and options
	private By statusDropdown = By.xpath("//label[text()='Status']/following::div[@class='oxd-select-wrapper'][1]");
	private By statusEnabledOption = By.xpath("//div[@role='listbox']//span[text()='Enabled']");
	private By statusDisabledOption = By.xpath("//div[@role='listbox']//span[text()='Disabled']");
	
	public AdminPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void waitForElementToBeVisible(By locator, int timeout) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
	    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public void pageRefresh() {
		driver.navigate().refresh();
	}
	
	public List<WebElement> DisplayMenu() {
		List<WebElement> menuList= driver.findElements(menu);
			return menuList;
	}
	public int DisplayMenuCount() {
		return driver.findElements(menu).size();
	}
	public void adminClick() {
		List<WebElement> menuList= driver.findElements(menu);
		for(WebElement list : menuList) {
			if(list.getText().equalsIgnoreCase("Admin")) {
				list.click();
				break;
			}
		}
	}
	
	public List<String> displayAdminRecord(String name) {
		//1. send username as Admin
		waitForElementToBeVisible(username, 10);
		driver.findElement(username).sendKeys(name);
		
		//2. click on search
		waitForElementToBeVisible(searchButton, 20);
		driver.findElement(searchButton).click();
		
		// 4. Wait and count records (excluding header row)
		waitForElementToBeVisible(recordAdminRow, 30);
		List<WebElement> rows = driver.findElements(recordAdminRow);
		System.out.println("Total records found: " + (rows.size()-1));
		List<String> rowTexts = new ArrayList<>();
		for(int i=0;i<(rows.size());i++) {
			String text=rows.get(i).getText();
			rowTexts.add(text);
		}
		return rowTexts;
	}
	public List<String> searchByUserRole() {
	    // 1. Click the User Role dropdown
	    waitForElementToBeVisible(userRoleDropdown, 10);
	    driver.findElement(userRoleDropdown).click();

	    // 2. Select 'Admin' from the dropdown
	    waitForElementToBeVisible(roleAdminOption, 20);
	    driver.findElement(roleAdminOption).click();

	    // 3. Click on Search
	    waitForElementToBeVisible(searchButton, 30);
	    driver.findElement(searchButton).click();

	    // 4. Wait and count records (excluding header row)
	    waitForElementToBeVisible(resultRows, 10);
	    List<WebElement> rows = driver.findElements(resultRows);
	    int recordCount = rows.size(); // 1st row is header
	    System.out.println("Total records found: " + (recordCount-1));
	    List<String> rowTexts = new ArrayList<>();
		for(int i=0;i<recordCount;i++) {
			String text=rows.get(i).getText();
			rowTexts.add(text);
		}
		return rowTexts;
	    
	}
	
	public List<String> searchByUserStatus(String status) {
	    // 1. Open the status dropdown
	    waitForElementToBeVisible(statusDropdown, 10);
	    driver.findElement(statusDropdown).click();

	    // 2. Select either "Enabled" or "Disabled"
	    if (status.equalsIgnoreCase("Enabled")) {
	        waitForElementToBeVisible(statusEnabledOption, 10);
	        driver.findElement(statusEnabledOption).click();
	    } else if (status.equalsIgnoreCase("Disabled")) {
	        waitForElementToBeVisible(statusDisabledOption, 10);
	        driver.findElement(statusDisabledOption).click();
	    } else {
	        System.out.println("Invalid status: " + status);
	    }

	    // 3. Click the search button
	    waitForElementToBeVisible(searchButton, 10);
	    driver.findElement(searchButton).click();

	    // 4. Wait and count the number of records
	    waitForElementToBeVisible(resultRows, 10);
	    List<WebElement> rows = driver.findElements(resultRows);

	    // Exclude header
	    int recordCount = rows.size();
	    System.out.println("Total records found for status '" + status + "': " +(recordCount-1));
	    List<String> rowTexts = new ArrayList<>();
		for(int i=0;i<recordCount;i++) {
			String text=rows.get(i).getText();
			rowTexts.add(text);
		}
		return rowTexts;
	}


	
}
