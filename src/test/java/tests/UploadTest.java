package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.UploadPage;
import utils.ConfigReader;

import java.io.File;

public class UploadTest extends BaseTest {
    @DataProvider(name = "fileData")
    public Object[][] fileData() {
        String filePath = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test"
                + File.separator + "resources" + File.separator + "uploadFile.txt";
        String unsupportedFile = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test"
                + File.separator + "resources" + File.separator + "unsupportedFile.exe";

        return new Object[][]{
                {filePath, "uploadFile.txt", unsupportedFile, "unsupportedFile.exe"}
        };
    }

    @Test(dataProvider = "fileData", priority = 13)
    public void verifyUploadFileName(String filePath, String fileName, String unsupportedFile, String unsupportedFileName) {
        driver.get(ConfigReader.getBaseUrl() + "/upload");
        UploadPage uploadPage = new UploadPage(driver);

        uploadPage.uploadFile(filePath);
        uploadPage.clickUploadButton();

        Assert.assertEquals(uploadPage.getUploadedFileName(), fileName);
    }

    @Test(dataProvider = "fileData", priority = 14)
    public void verifyUnsupportedFileUpload(String filePath, String fileName, String unsupportedFile, String unsupportedFileName) {
        driver.get(ConfigReader.getBaseUrl() + "/upload");
        UploadPage uploadPage = new UploadPage(driver);

        uploadPage.uploadFile(unsupportedFile);
        uploadPage.clickUploadButton();

        Assert.assertTrue(uploadPage.getPageHeading().contains("File Uploaded!"));
        Assert.assertEquals(uploadPage.getUploadedFileName(), unsupportedFileName);
    }

    @Test(dataProvider = "fileData", priority = 15)
    public void verifyUploadPageTitleAndForm(String filePath, String fileName, String unsupportedFile, String unsupportedFileName) {
        driver.get(ConfigReader.getBaseUrl() + "/upload");
        UploadPage uploadPage = new UploadPage(driver);

        Assert.assertEquals(uploadPage.getPageHeading(), "File Uploader");
        Assert.assertTrue(uploadPage.isUploadFormVisible());
    }
}
