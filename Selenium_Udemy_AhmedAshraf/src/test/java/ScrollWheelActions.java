import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ScrollWheelActions {

    WebDriver driver;
    Actions action;
    By scrollText = By.id("scroll_text");


    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/Pages/scrolling.html");
    }

    @Test
    public void scrollToElement() {
        action = new Actions(driver);
        action.scrollToElement(findElement(scrollText)).perform();

    }

    @Test
    public void scrollByGivenAmount() {
        action = new Actions(driver);


    }

    @Test
    public void scrollFromAnElementByAGivenAmount() {
        action = new Actions(driver);


    }

    @Test
    public void scrollFromAnElementWithAnOffset() {
        action = new Actions(driver);

    }

    @Test
    public void scrollFromAOffsetOfOriginElementByGivenAmount() {
        action = new Actions(driver);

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
