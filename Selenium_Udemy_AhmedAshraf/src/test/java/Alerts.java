import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Alerts {

    WebDriver driver;
    By jsAlert = By.cssSelector("[onclick=\"jsAlert()\"]");
    By jsConfirm = By.cssSelector("[onclick=\"jsConfirm()\"]");
    By jsPrompt = By.cssSelector("[onclick=\"jsPrompt()\"]");


    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://the-internet.herokuapp.com/javascript_alerts");
    }

    @Test
    public void jsConfirm() {

        findElement(jsAlert).click();
        driver.switchTo().alert().accept();
    }

    @Test
    public void jsDismiss() {

        findElement(jsConfirm).click();
        driver.switchTo().alert().dismiss();
    }

    @Test
    public void jsAlert() { // getText

        findElement(jsAlert).click();
        System.out.println(driver.switchTo().alert().getText());
    }

    @Test
    public void jsPrompt() {  // send text
        findElement(jsPrompt).click();
        driver.switchTo().alert().sendKeys("Welcome to the App");
        driver.switchTo().alert().accept();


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
