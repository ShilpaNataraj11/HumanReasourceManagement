package com.orangehrm.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseTest;

public class AdminTests extends BaseTest {
	
	@BeforeClass
	public void LoginPageRequest() {
	    lp.login("Admin", "admin123");
	}

	
	@Test(priority=1)
	public void dashboardMenuList() {
	    test = extent.createTest("Dashboard Menu List Verification");

	    try {
	        int listCount = ap.DisplayMenuCount();
	        test.info("Menu count: " + listCount);

	        List<WebElement> menu = ap.DisplayMenu();
	        test.info("Dashboard Menu:");
	        for(WebElement list : menu) {
	            test.info(" - " + list.getText());
	        }

	        ap.adminClick();
	        test.pass("Admin menu clicked successfully.");
	    } catch (Exception e) {
	        test.fail("Failed: " + e.getMessage());
	    }
	}

	
	@Test(priority=2)
	public void searchUserName() {
	    test = extent.createTest("Search by Username - Admin");

	    try {
	        List<String> rowTexts = ap.displayAdminRecord("Admin");
	        test.info("Searching for username: Admin");

	        if (rowTexts.isEmpty()) {
	            test.warning("No records found for username: Admin");
	        } else {
	            test.info("Records found for Admin username:");
	            for (String row : rowTexts) {
	                test.info(row);
	            }
	        }

	        ap.pageRefresh();
	        test.pass("Search by username test completed successfully.");
	    } catch (Exception e) {
	        test.fail("Error during username search: " + e.getMessage());
	    }
	}

	
	@Test(priority=3)
	public void testSearchByUserRole() {
	    test = extent.createTest("Search by User Role - Admin");

	    try {
	        List<String> rowTexts = ap.searchByUserRole();
	        test.info("Searching for user role: Admin");

	        if (rowTexts.isEmpty()) {
	            test.warning("No records found for role: Admin");
	        } else {
	            test.info("Records found for Admin user role:");
	            for (String row : rowTexts) {
	                test.info(row);
	            }
	        }

	        ap.pageRefresh();
	        test.pass("Search by user role test completed successfully.");
	    } catch (Exception e) {
	    	test.fail("Error during user role search: " + e.getMessage());
	    }
	}

	
	@Test(priority=4)
	public void testSearchByUserStatusEnabled() {
	    test = extent.createTest("Search by User Status (Enabled & Disabled)");

	    try {
	        List<String> enabledRows = ap.searchByUserStatus("Enabled");
	        test.info("Enabled Status Records:");
	        for (String row : enabledRows) {
	            test.info(row);
	        }

	        ap.pageRefresh();
	        test.info("Page refreshed.");

	        List<String> disabledRows = ap.searchByUserStatus("Disabled");
	        test.info("Disabled Status Records:");
	        for (String row : disabledRows) {
	            test.info(row);
	        }

	        test.pass("Successfully searched by both Enabled and Disabled statuses.");
	    } catch (Exception e) {
	        test.fail("Error during search by user status: " + e.getMessage());
	    }
	}


}
