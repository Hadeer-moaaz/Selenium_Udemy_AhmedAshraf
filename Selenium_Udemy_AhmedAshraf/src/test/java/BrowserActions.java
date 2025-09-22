import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BrowserActions {


    WebDriver driver;

    @Test
    public void TestCases() {    //ctrl + Alt + L
        driver = new ChromeDriver();
       // setPosition(100, 100);
        setSize(430,932);
        navigateTo("https://www.google.com");
        navigateTo("https://www.bing.com/");
        navigateBack();
        navigateForward();
        refresh();
        getCurrentUrl();
        getTitle();
      //  getPageSource();
        getWindowHandle();
            }

    public void navigateTo (String url){
        driver.navigate().to(url);
    }

    public void navigateBack (){
        driver.navigate().back();
    }

    public void navigateForward (){
        driver.navigate().forward();
    }

    public void refresh (){
        driver.navigate().refresh();
    }

    public void maximize (){
        driver.manage().window().maximize();
    }

    public void minimize (){
        driver.manage().window().minimize();
    }

    public void setPosition ( int x, int y){
        // Point point = new Point(100,100);
        driver.manage().window().setPosition(new Point(x,y)); // anonymous object
    }

    public void setSize( int width, int height){
        // Dimension dimension = new Dimension(100,100);
        driver.manage().window().setSize(new Dimension(width,height)); // anonymous object
    }

    public void getCurrentUrl (){
        String url = driver.getCurrentUrl();
        System.out.printf("Current URL is:" + url);
    }

    public void getTitle (){
        String Title = driver.getTitle();
        System.out.printf("Current Title is:" + Title);
    }

    public void getPageSource (){
        String PageSource = driver.getPageSource();
        System.out.printf("Current PageSource is:" + PageSource);
    }

    public void getWindowHandle (){
        String WindowHandle = driver.getWindowHandle();
        System.out.printf("Current WindowHandle is:" + WindowHandle);
    }

    public void quit (){
        driver.quit();
    }
}
