package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DynamicPage;
import utils.ConfigReader;

public class DynamicTest extends BaseTest {
    @DataProvider(name = "dynamicData")
    public Object[][] dynamicData() {
        return new Object[][]{
                {"Hello World!"}
        };
    }

    @Test(dataProvider = "dynamicData", priority = 16)
    public void verifyStartButtonShowsElement(String expectedText) {
        driver.get(ConfigReader.getBaseUrl() + "/dynamic_loading/1");
        DynamicPage dynamicPage = new DynamicPage(driver);

        dynamicPage.clickStart();
        dynamicPage.waitForLoadedText();

        Assert.assertTrue(dynamicPage.verifyElementVisible());
    }

    @Test(dataProvider = "dynamicData", priority = 17)
    public void verifyLoadedTextMessage(String expectedText) {
        driver.get(ConfigReader.getBaseUrl() + "/dynamic_loading/1");
        DynamicPage dynamicPage = new DynamicPage(driver);

        dynamicPage.clickStart();
        dynamicPage.waitForLoadedText();

        Assert.assertEquals(dynamicPage.getLoadedText(), expectedText);
    }

    @Test(dataProvider = "dynamicData", priority = 18)
    public void verifyElementReappearsAfterRefresh(String expectedText) {
        driver.get(ConfigReader.getBaseUrl() + "/dynamic_loading/1");
        DynamicPage dynamicPage = new DynamicPage(driver);

        dynamicPage.clickStart();
        dynamicPage.waitForLoadedText();
        dynamicPage.refreshPage();
        dynamicPage.clickStart();
        dynamicPage.waitForLoadedText();

        Assert.assertTrue(dynamicPage.verifyElementVisible());
        Assert.assertEquals(dynamicPage.getLoadedText(), expectedText);
    }
}
