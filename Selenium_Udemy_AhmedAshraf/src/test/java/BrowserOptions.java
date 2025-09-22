import org.openqa.selenium.Dimension;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BrowserOptions {

    // page: https://www.selenium.dev/documentation/webdriver/drivers/options/

    WebDriver driver;

    @Test
    public void arguments() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
      //  options.addArguments("--headless"); // means browser (GUI) will open but will not appear on the screen
        options.setBrowserVersion("latest");
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);//	interactive	DOM access is ready, but other resources like images may still be loading
        options.setAcceptInsecureCerts(true);

        driver = new ChromeDriver(options);
        navigateTo("https://the-internet.herokuapp.com/dropdown");

    }


    public void navigateTo(String url) {
        driver.navigate().to(url);
    }
}
