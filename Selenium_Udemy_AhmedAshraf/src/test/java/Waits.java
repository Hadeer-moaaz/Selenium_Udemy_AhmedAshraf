import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Waits {
    WebDriver driver;
    WebDriverWait wait;
    ChromeOptions chromeOptions;

    By example1Field = By.partialLinkText("Element on page that is hidden");
    By example2Field = By.partialLinkText("Element rendered after the fact");
    By startBtn = By.cssSelector("#start >button");
    By msg = By.cssSelector("#finish >h4");


    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver(chromeOptions);
        maximize();
        navigateTo("https://the-internet.herokuapp.com/dynamic_loading");
    }

    @Test
    public void implicitWait() {

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        clicking(example2Field);
        clicking(startBtn);
        String massage = findElement(msg).getText();
        System.out.println(massage);

    }

    @Test
    public void explicitWaitUsingExpectedConditions() {
        new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until(ExpectedConditions.and(ExpectedConditions.visibilityOfElementLocated(example1Field)
                , ExpectedConditions.elementToBeClickable(example1Field))); //// write more than one condition
        clicking(example1Field);
        clicking(startBtn);

/*     new WebDriverWait(driver, Duration.ofSeconds(5))   // write only one condition
        .until(ExpectedConditions.visibilityOfElementLocated(msg));
 */
        wait.until(ExpectedConditions.visibilityOfElementLocated(msg)); // write only one condition
        String massage = findElement(msg).getText();
        System.out.println(massage);

    }

    @Test
    public void explicitWaitUsingLambda() {

        new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until( d->
                {
                    WebElement element = findElement(example1Field);
                    return element.isDisplayed() && element.isEnabled();
                }
        );
        clicking(example1Field);
        clicking(startBtn);
        wait.until(d -> findElement(msg).isDisplayed());
        String massage = findElement(msg).getText();
        System.out.println(massage);

    }

    @Test
    public void fluentWait() {

        /* pageLoadStrategy
        chromeOptions = new ChromeOptions();
        chromeOptions.setPageLoadStrategy(PageLoadStrategy.NONE);
        means that don't wait until the page is loaded.

normal	complete	Used by default, waits for all resources to download
eager	interactive	DOM access is ready, but other resources like images may still be loading
none	Any	Does not block WebDriver at all
         */
        clicking(example2Field);
        clicking(startBtn);

        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(5))
                .pollingEvery(Duration.ofMillis(300L))
                .withMessage("element is not visible, locator " + msg.toString())
                .ignoring(NoSuchElementException.class)
                .until(d -> findElement(msg).isDisplayed());

        String massage = findElement(msg).getText();
        System.out.println(massage);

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
