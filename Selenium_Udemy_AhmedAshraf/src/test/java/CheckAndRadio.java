import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CheckAndRadio {
    WebDriver driver;

    By noClub = By.id("noClub");
    By AlAhly = By.id("Ahly");
    By college = By.id("radio-button-2");


    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/Pages/checkbox_Radio.html");
    }

    @Test
    public void testCheckBoxes() {

        System.out.println("Al_Ahly is selected? " + findElement(AlAhly).isSelected()); //T or F
        findElement(noClub).click();

    }

    @Test
    public void testRadioButton() {

        findElement(college).click();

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
