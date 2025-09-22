import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class NestedFrame {

    WebDriver driver;
    By leftFrame = By.xpath("//body[contains(text(),'LEFT')]");
    By bottomFrame = By.xpath("//body[contains(text(),'BOTTOM')]");

    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://the-internet.herokuapp.com/nested_frames");
    }

    @Test
    public void frame() {
        // parent > top > left > top > bottom
        driver.switchTo().frame("frame-top").switchTo().frame("frame-left");
        System.out.println(findElement(leftFrame).getText());

        driver.switchTo().defaultContent().switchTo().frame("frame-bottom");
        System.out.println(findElement(bottomFrame).getText());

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

