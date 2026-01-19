package org.automation.testing.tests;

import org.automation.testing.baseclass.BaseClass;
import org.automation.testing.exceldata.ExcelDataGenerator;
import org.automation.testing.pages.AdminPage;
import org.automation.testing.pages.LoginPage;
import org.automation.testing.utility.Utility;
import org.testng.annotations.Test;

import java.io.IOException;

public class TC_002_Validate_Admin_Search extends BaseClass {

    @Test
    public void admin_Search() throws IOException, InterruptedException {
        LoginPage login = new LoginPage(driver);
        AdminPage admin =new AdminPage(driver);

        login.enterUserName((String) Utility.fetchPropertyValue("username")); //type cast Object to String
        login.enterPassword((String) Utility.fetchPropertyValue("password"));
        login.clickLoginButton();
        Thread.sleep(4000);

        admin.adminButton();
        Thread.sleep(4000);
        System.out.println("Admin button is clicked");
        admin.systemUserUsername();
        Thread.sleep(2000);
        System.out.println("System username is entered");
        admin.searchButton();
        Thread.sleep(4000);
        System.out.println("Admin search button is clicked");

    }
}
