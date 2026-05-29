package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CheckboxPage;
import utils.ConfigReader;

public class CheckboxTest extends BaseTest {
    @DataProvider(name = "checkboxData")
    public Object[][] checkboxData() {
        return new Object[][]{
                {"checkbox test"}
        };
    }

    @DataProvider(name = "dropdownData")
    public Object[][] dropdownData() {
        return new Object[][]{
                {"Option 1", "Option 2"}
        };
    }

    @Test(dataProvider = "checkboxData", priority = 9)
    public void verifyCheckboxOneCanBeCheckedAndUnchecked(String testName) {
        driver.get(ConfigReader.getBaseUrl() + "/checkboxes");
        CheckboxPage checkboxPage = new CheckboxPage(driver);

        checkboxPage.checkCheckboxOne();

        Assert.assertTrue(checkboxPage.isCheckboxOneSelected());
        checkboxPage.uncheckCheckboxOne();

        Assert.assertFalse(checkboxPage.isCheckboxOneSelected());
    }

    @Test(dataProvider = "checkboxData", priority = 10)
    public void verifyCheckboxTwoStateAndToggle(String testName) {
        driver.get(ConfigReader.getBaseUrl() + "/checkboxes");
        CheckboxPage checkboxPage = new CheckboxPage(driver);

        boolean beforeClick = checkboxPage.isCheckboxTwoSelected();
        checkboxPage.toggleCheckboxTwo();

        Assert.assertNotEquals(checkboxPage.isCheckboxTwoSelected(), beforeClick);
    }

    @Test(dataProvider = "dropdownData", priority = 11)
    public void verifyEachDropdownOption(String optionOne, String optionTwo) {
        driver.get(ConfigReader.getBaseUrl() + "/dropdown");
        CheckboxPage checkboxPage = new CheckboxPage(driver);

        checkboxPage.selectDropdownOption(optionOne);
        Assert.assertEquals(checkboxPage.getSelectedOption(), optionOne);

        checkboxPage.selectDropdownOption(optionTwo);
        Assert.assertEquals(checkboxPage.getSelectedOption(), optionTwo);
    }

    @Test(dataProvider = "checkboxData", priority = 12)
    public void verifyDropdownCount(String testName) {
        driver.get(ConfigReader.getBaseUrl() + "/dropdown");
        CheckboxPage checkboxPage = new CheckboxPage(driver);

        Assert.assertEquals(checkboxPage.getDropdownOptionCount(), 3);
    }
}
