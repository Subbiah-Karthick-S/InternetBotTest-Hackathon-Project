package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.AlertPage;
import utils.ConfigReader;

public class AlertTest extends BaseTest {
    @DataProvider(name = "promptData")
    public Object[][] promptData() {
        return new Object[][]{
                {"InternetBot Prompt Text"}
        };
    }

    @Test(dataProvider = "promptData", priority = 5)
    public void verifyJsAlertAccept(String promptText) {
        driver.get(ConfigReader.getBaseUrl() + "/javascript_alerts");
        AlertPage alertPage = new AlertPage(driver);

        alertPage.clickJsAlert();
        alertPage.acceptAlert();

        Assert.assertEquals(alertPage.getResultMessage(), "You successfully clicked an alert");
    }

    @Test(dataProvider = "promptData", priority = 6)
    public void verifyJsConfirmDismiss(String promptText) {
        driver.get(ConfigReader.getBaseUrl() + "/javascript_alerts");
        AlertPage alertPage = new AlertPage(driver);

        alertPage.clickJsConfirm();
        alertPage.dismissAlert();

        Assert.assertTrue(alertPage.getResultMessage().contains("Cancel"));
    }

    @Test(dataProvider = "promptData", priority = 7)
    public void verifyJsPromptAccept(String promptText) {
        driver.get(ConfigReader.getBaseUrl() + "/javascript_alerts");
        AlertPage alertPage = new AlertPage(driver);

        alertPage.clickJsPrompt();
        alertPage.enterPromptText(promptText);
        alertPage.acceptAlert();

        Assert.assertEquals(alertPage.getResultMessage(), "You entered: " + promptText);
    }

    @Test(dataProvider = "promptData", priority = 8)
    public void verifyResultTextChangesForDifferentAlerts(String promptText) {
        driver.get(ConfigReader.getBaseUrl() + "/javascript_alerts");
        AlertPage alertPage = new AlertPage(driver);

        alertPage.clickJsAlert();
        alertPage.acceptAlert();
        Assert.assertEquals(alertPage.getResultMessage(), "You successfully clicked an alert");

        alertPage.clickJsConfirm();
        alertPage.dismissAlert();
        Assert.assertEquals(alertPage.getResultMessage(), "You clicked: Cancel");
    }
}
