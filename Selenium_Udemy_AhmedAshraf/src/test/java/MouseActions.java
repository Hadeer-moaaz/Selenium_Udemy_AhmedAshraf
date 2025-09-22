import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class MouseActions {

    WebDriver driver;
    Actions action;

    By rightClickBtn = By.id("riClickBtn");
    By avatar = By.cssSelector("[alt=\"User Avatar\"]"); // match the 3 images, but selenium always choose first image.
    By doubleClickBtn = By.id("dblClickBtn");
    By DragElement = By.cssSelector("[alt=\"my Image\"]");
    By DropElement = By.id("dropZone");

    @Test //right click
    public void contextClick() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/Pages/mouse.html");
        action = new Actions(driver);
        action.contextClick(findElement(rightClickBtn)).perform();

        reset();

    }

    @Test //hovering
    public void MoveToElement() {

        driver = new ChromeDriver();
        maximize();
        navigateTo("https://the-internet.herokuapp.com/hovers");
        action = new Actions(driver);
        action.moveToElement(findElement(avatar)).perform();

        reset();

    }

    @Test // Double Click
    public void DoubleClick() {

        driver = new ChromeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/Pages/mouse.html");
        action = new Actions(driver);
        action.doubleClick(findElement(doubleClickBtn)).perform();

        reset();
    }

    @Test
    public void DragAndDropOnElement() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/Pages/dragDrop.html");
        action = new Actions(driver);
        action.dragAndDrop(findElement(DragElement), findElement(DropElement)).perform();

        reset();
    }

    @Test
    public void clickAndHold() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/Pages/dragDrop.html");
        action = new Actions(driver);
        action.clickAndHold(findElement(DragElement))
                .moveToElement(findElement(DropElement))
                .release()
                .perform();

        reset();

    }


    @Test
    public void clickAndRelease() {

    }

    @Test
    public void BackClick() {

    }

    @Test
    public void ForwardClick() {

    }

    @Test
    public void MoveByOffset() {

    }

    @Test
    public void OffsetFromElement() {

    }

    @Test
    public void OffsetFromViewport() {

    }

    @Test
    public void OffsetFromCurrentPointerLocation() {

    }

    @Test
    public void DragAndDropByOffset() {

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
