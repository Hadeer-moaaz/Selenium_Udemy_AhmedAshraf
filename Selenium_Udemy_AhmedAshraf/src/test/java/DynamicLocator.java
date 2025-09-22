import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DynamicLocator {

    WebDriver driver;
    By openJSFoundation = By.xpath("(//li[@class=\"dropdown\"] /a)[4]");

    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://jqueryui.com/");
    }

    @Test
    public void Dl() {
        new Actions(driver).moveToElement(findElement(openJSFoundation))
                .perform();
        chooseOption("Join");


    }

    //DON'T FORGET WAITS
    public void chooseOption(String option) {  // pass the option as a variable or parameter

        findElement(By.xpath("//a[.='"+ option +"']")).click();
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


