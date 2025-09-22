import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class TakeScreenshots {

    WebDriver driver;
    By dynamicLoading = By.partialLinkText("Dynamic Loading");



    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://the-internet.herokuapp.com");
    }

    @Test
    public void takeScreenshot() throws IOException {

        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("src/test/resources/test.png");
        FileUtils.copyFile(src,dest);
    }

    @Test
    public void takeScreenshotForElement() throws IOException {

        File src = findElement(dynamicLoading).getScreenshotAs(OutputType.FILE);
        File dest = new File("src/test/resources/dynamicLoadingSC.png");
        FileUtils.copyFile(src,dest);
    }

    public void maximize() {
        driver.manage().window().maximize();
    }
    public void navigateTo(String url) {
        driver.navigate().to(url);
    }
    public WebElement findElement(By by) {
        return driver.findElement(by);
    }

}
