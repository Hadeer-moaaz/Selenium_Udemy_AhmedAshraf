import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class DropDown {
    WebDriver driver;

    By dropDown = By.id("dropdown");



    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://the-internet.herokuapp.com/dropdown");
    }

    @Test
    public void testDropDown() {

        Select select =  new Select(findElement(dropDown));
        select.selectByValue("2");
        System.out.println(select.getOptions().size());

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

}
