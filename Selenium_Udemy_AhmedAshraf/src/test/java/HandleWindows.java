import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HandleWindows {

    WebDriver driver;
    By clickHereBtn = By.cssSelector(".example > a");

    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://the-internet.herokuapp.com/windows");
    }

    @Test
    public void window() {
        String parent = driver.getWindowHandle(); // will open The internet page only
        findElement(clickHereBtn).click();
        String child = driver.getWindowHandles().toArray()[1].toString(); // will open The internet, New Window
        driver.switchTo().window(child);

        driver.switchTo().newWindow(WindowType.TAB).navigate().to("https://www.udemy.com/"); // switch to new tab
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
