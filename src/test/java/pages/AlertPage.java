package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AlertPage extends BasePage {
    @FindBy(css = "button[onclick='jsAlert()']")
    private WebElement jsAlertButton;

    @FindBy(css = "button[onclick='jsConfirm()']")
    private WebElement jsConfirmButton;

    @FindBy(css = "button[onclick='jsPrompt()']")
    private WebElement jsPromptButton;

    @FindBy(id = "result")
    private WebElement resultMessage;

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    public void clickJsAlert() {
        click(jsAlertButton);
    }

    public void clickJsConfirm() {
        click(jsConfirmButton);
    }

    public void clickJsPrompt() {
        click(jsPromptButton);
    }

    public void enterPromptText(String text) {
        enterAlertText(text);
    }

    public String getResultMessage() {
        return getText(resultMessage);
    }
}
