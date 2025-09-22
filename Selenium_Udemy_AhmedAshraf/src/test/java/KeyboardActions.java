import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class KeyboardActions {

    WebDriver driver;
    Actions action;

    By rightClickBtn = By.id("riClickBtn");
    By typeField = By.id("target");


    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://the-internet.herokuapp.com/key_presses");
    }

    @Test
    public void sendKeys() {
        action = new Actions(driver);
        action.keyDown(Keys.SHIFT)   // type All caps
                .sendKeys(findElement(typeField), "ahmed")
                .perform();

        reset();

    }

    @Test
    public void KeyDown() {


    }

    @Test
    public void KeyUp() {

    }

    @Test
    public void copyAndPaste() {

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

    public void reset (){
        ((RemoteWebDriver) driver).resetInputState();
    }
}
