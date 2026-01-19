package org.automation.testing.tests;

import org.automation.testing.baseclass.BaseClass;
import org.automation.testing.pages.AdminPg;
import org.automation.testing.pages.Lpage;
import org.automation.testing.utility.Utility;
import org.testng.annotations.Test;

import java.io.IOException;

public class TC_001_AdminTest extends BaseClass {

    @Test
    public void adminTest() throws InterruptedException, IOException {
        Lpage login = new Lpage(driver);
        login.username.sendKeys((String) Utility.fetchPropertyValue("username"));
        login.password.sendKeys((String) Utility.fetchPropertyValue("password"));
        login.loginBtn.click();

        AdminPg ad = new AdminPg(driver);
        ad.adminBtn.click();
        Thread.sleep(3000);
        System.out.println("Admin button is clicked");
        ad.systemUsername.sendKeys((String) Utility.fetchPropertyValue("systemUsername"));
        Thread.sleep(3000);
        System.out.println("System username is entered");
        ad.searchBtn.click();
        Thread.sleep(4000);
        System.out.println("Admin search button is clicked");
    }
}
