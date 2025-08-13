package com.orangehrm.tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.orangehrm.base.BaseTest;
import com.orangehrm.utils.ExcelUtil;
import com.orangehrm.utils.ScreenshotUtil;

public class LoginTests extends BaseTest {
    @BeforeClass    
    public void setUpTestData() {
        try {
            ExcelUtil.setExcelFile("C:\\Shilpa\\HumanReasourceManagement\\testdata\\LoginTestData.xlsx");
        } catch (Exception e) {
            System.out.println("Error reading Excel: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test
    public void loginTestFromExcel() {
    	System.out.println("entering to read");
        String[][] data=ExcelUtil.getCellData();
        int i=0;
        for (String[] logindata : data) {
        	String username = logindata[0];
        	String password = logindata[1];
        	// Create a test in Extent Report
            test = extent.createTest("Login Test: " + username);
            System.out.println("Testing: " + username + " / " + password);

            lp.login(username, password);
            String screenshotName = "Login_" + username + "_" + (i++);
            ScreenshotUtil.captureScreenshot(driver, screenshotName);
            String screenshotPath = "./screenshots/" + screenshotName + ".png";
            if(!(lp.isErrorVisible())) {
            	test.pass("Login successful for: " + username,
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            	lp.logout(); //validation of user logged in or not
            	test.info("User logged out");
            }
            else {
            	test.fail("Invalid credentials for: " + username);
                test.info("Error Message: " + lp.getErrorMessage(),
                          MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            }
        }
    }
}
