import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class JS {

    WebDriver driver;

    @Test
    public void arguments() {
        driver = new ChromeDriver();

        driver.get("https://aa-practice-test-automation.vercel.app/Pages/scrolling.html");
        ((JavascriptExecutor)driver).
                executeScript("arguments[0].scrollIntoView();",driver.findElement(By.name("scroll_text")));


    }
}


