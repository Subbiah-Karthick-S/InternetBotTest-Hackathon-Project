package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class CheckboxPage extends BasePage {
    @FindBy(css = "#checkboxes input")
    private List<WebElement> checkboxes;

    @FindBy(id = "dropdown")
    private WebElement dropdown;

    public CheckboxPage(WebDriver driver) {
        super(driver);
    }

    public void checkCheckboxOne() {
        WebElement checkboxOne = checkboxes.get(0);
        if (!checkboxOne.isSelected()) {
            click(checkboxOne);
        }
    }

    public void uncheckCheckboxOne() {
        WebElement checkboxOne = checkboxes.get(0);
        if (checkboxOne.isSelected()) {
            click(checkboxOne);
        }
    }

    public void toggleCheckboxTwo() {
        click(checkboxes.get(1));
    }

    public boolean isCheckboxOneSelected() {
        waitForElement(checkboxes.get(0));
        return checkboxes.get(0).isSelected();
    }

    public boolean isCheckboxTwoSelected() {
        waitForElement(checkboxes.get(1));
        return checkboxes.get(1).isSelected();
    }

    public void selectDropdownOption(String optionText) {
        waitForElement(dropdown);
        Select select = new Select(dropdown);
        select.selectByVisibleText(optionText);
    }

    public String getSelectedOption() {
        waitForElement(dropdown);
        Select select = new Select(dropdown);
        return select.getFirstSelectedOption().getText();
    }

    public int getDropdownOptionCount() {
        waitForElement(dropdown);
        Select select = new Select(dropdown);
        return select.getOptions().size();
    }
}
