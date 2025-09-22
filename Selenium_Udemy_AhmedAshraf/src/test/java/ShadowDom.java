import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ShadowDom{
    WebDriver driver;

    By shadowHost = By.id("shadow_host");
    By input = By.cssSelector("[type=\"text\"]");


    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("http://watir.com/examples/shadow_dom.html");
    }

    @Test(priority = 0)
    public void shadowDomTC() {

        findElement(shadowHost).getShadowRoot().findElement(input).sendKeys("Admin");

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
