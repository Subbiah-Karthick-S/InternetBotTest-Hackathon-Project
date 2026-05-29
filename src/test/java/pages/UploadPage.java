package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UploadPage extends BasePage {
    @FindBy(id = "file-upload")
    private WebElement chooseFileButton;

    @FindBy(id = "file-submit")
    private WebElement uploadButton;

    @FindBy(id = "uploaded-files")
    private WebElement uploadedFileName;

    @FindBy(css = "h3")
    private WebElement pageHeading;

    public UploadPage(WebDriver driver) {
        super(driver);
    }

    public void uploadFile(String filePath) {
        uploadFile(chooseFileButton, filePath);
    }

    public void clickUploadButton() {
        click(uploadButton);
    }

    public String getUploadedFileName() {
        return getText(uploadedFileName);
    }

    public String getPageHeading() {
        return getText(pageHeading);
    }

    public boolean isUploadFormVisible() {
        return isDisplayed(chooseFileButton) && isDisplayed(uploadButton);
    }
}
