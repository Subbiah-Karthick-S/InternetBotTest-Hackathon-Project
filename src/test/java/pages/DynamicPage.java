package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class DynamicPage extends BasePage {
    @FindBy(css = "#start button")
    private WebElement startButton;

    @FindBy(id = "finish")
    private WebElement finishText;

    public DynamicPage(WebDriver driver) {
        super(driver);
    }

    public void clickStart() {
        click(startButton);
    }

    public void waitForLoadedText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getTimeout()));
        wait.until(ExpectedConditions.visibilityOf(finishText));
    }

    public String getLoadedText() {
        return getText(finishText);
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public boolean verifyElementVisible() {
        return isDisplayed(finishText);
    }
}
