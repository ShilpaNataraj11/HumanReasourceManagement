package com.orangehrm.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.orangehrm.pages.AdminPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ExtentReportManager;

public class BaseTest {
public WebDriver driver;
public LoginPage lp;
public AdminPage ap;

public static ExtentReports extent;
public static ExtentTest test;

@BeforeSuite
public void startReport() {
    extent = ExtentReportManager.getExtentReports();
}
@BeforeTest
public void setup()
{
	driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	lp=new LoginPage(driver);
	ap=new AdminPage(driver);
}

@AfterSuite
public void tearDownReport() {
    extent.flush();
}

}
