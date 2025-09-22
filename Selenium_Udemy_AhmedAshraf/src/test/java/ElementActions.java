import org.junit.Before;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.pagefactory.ByAll;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;

public class ElementActions {
    WebDriver driver;

    By userName = new ByChained(By.id("loginForm"), By.id("inputUsername")); //chained locator strategy
    By password = By.cssSelector("[type=\"password\"]");
    By loginButton = RelativeLocator.with(By.tagName("button")).below(password);
    By loginFields = new ByAll(By.id("inputUsername"), By.cssSelector("[type=\"password\"]"));
    By uploadFiles = By.partialLinkText("Upload Files");
    By file = By.id("regularFileInput");
    By text = By.cssSelector("div >h3");

    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/");
    }

    @Test(priority = 0)
        public void login() {
        type(userName, "admin");
        System.out.println(findElement(userName).isDisplayed());
        System.out.println(findElement(userName).isEnabled());
        type(password, "admin");
        clicking(loginButton);
        clicking(uploadFiles);

        // driver.findElements(loginFields).getFirst().sendKeys("admin");
        // driver.findElements(loginFields).getLast().sendKeys("admin");

    }

    @Test(priority = 1)
    public void uploadFile() {
        uploadFile(file, "src\\test\\resources\\test.txt");
    }

    @Test(priority = 2)
    public void getText() {
        getText(text);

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

    public void clicking(By by) {
        driver.findElement(by).click();
    }

    public void clear(By by) {
        driver.findElement(by).clear();
    }

    public void type(By by, String text) {
        clear(by);
        driver.findElement(by).sendKeys(text);
    }

    public void uploadFile(By by, String filePath) {
        String userDir = System.getProperty("user.dir");
        System.out.println(userDir);
        findElement(by).sendKeys(userDir + File.separator + filePath);
    }

    public String getText (By by){

        String text = driver.findElement(by).getText();
        System.out.println(text);
        return text;
    }
}
