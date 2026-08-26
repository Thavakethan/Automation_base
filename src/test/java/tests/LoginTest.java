package tests;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ExcelUtils;
import utils.ExtentReportManager;
import utils.Log;

import java.io.IOException;
import java.time.Duration;

public class LoginTest extends BaseTest {

    @DataProvider(name = "LoginData")
    public Object[][] getLoginData() throws IOException {

        String filePath = System.getProperty("user.dir") + "/testdata/testdata.xlsx";
        ExcelUtils.loadExcel(filePath, "Sheet1");
        int rowCount = ExcelUtils.getRowCount();
        Object[][] data = new Object[rowCount - 1][2];

        for (int i = 1; i < rowCount; i++) {

            data[i - 1][0] = ExcelUtils.getCellData(i, 0);    // Username
            data[i - 1][1] = ExcelUtils.getCellData(i, 1);    // Password
        }
        ExcelUtils.closeExcel();
        return data;
    }

    @DataProvider(name="LoginData2")
    public Object[][] getData(){

        return new Object[][] {
                {"user1","pass1"},
                {"user2","pass2"},
                {"user3","pass3"}
        };
    }

    @Test(dataProvider = "LoginData")
    public void testValidLogin(String username, String password) {
        Log.info("Starting login test...");
        test = ExtentReportManager.createTest("Login Test - " + username);

        test.info("Navigating to URL");
        LoginPage loginPage = new LoginPage(driver);
        Log.info("Adding credentials");
        test.info("Adding Credentails");
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        test.info("Clicking on Login button");
        loginPage.clickSignIn();

        boolean isDashboardDisplayed = loginPage.isDashboardDisplayed();
        test.info("Dashboard displayed: " + isDashboardDisplayed);

        Assert.assertTrue(
                isDashboardDisplayed,
                "Login failed - Dashboard heading is not displayed"
        );
        test.pass("Login successful - Dashboard heading is displayed");
    }
}

//        System.out.println("Title of the Page :" + driver.getTitle());
//        Log.info("Verifying page title");
//        test.info("Verifying page title");
//        Assert.assertEquals(driver.getTitle(), "Sign In | Rajan Suppliers");
//        test.pass("Login Successful");
//    }
