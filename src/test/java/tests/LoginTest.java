package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {"tomsmith", "SuperSecretPassword!"}
        };
    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][]{
                {"tomsmith", "wrongPassword"}
        };
    }

    @Test(dataProvider = "loginData", priority = 1)
    public void verifySuccessfulLogin(String userName, String password) {
        driver.get(ConfigReader.getBaseUrl() + "/login");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(userName, password);

        Assert.assertTrue(loginPage.isLogoutButtonVisible());
    }

    @Test(dataProvider = "invalidLoginData", priority = 2)
    public void verifyInvalidLogin(String userName, String password) {
        driver.get(ConfigReader.getBaseUrl() + "/login");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(userName, password);

        Assert.assertTrue(loginPage.getErrorMessage().contains("Your password is invalid!"));
    }

    @Test(dataProvider = "loginData", priority = 3)
    public void verifySuccessMessage(String userName, String password) {
        driver.get(ConfigReader.getBaseUrl() + "/login");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(userName, password);

        Assert.assertTrue(loginPage.getSuccessMessage().contains("You logged into a secure area!"));
    }

    @Test(dataProvider = "loginData", priority = 4)
    public void verifyLogout(String userName, String password) {
        driver.get(ConfigReader.getBaseUrl() + "/login");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(userName, password);
        loginPage.logout();

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }
}
