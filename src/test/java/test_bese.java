import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class test_bese {
    WebDriver driver;
    @BeforeMethod
    public void Open_browser() {
        driver = new ChromeDriver();
      driver.manage().window().setSize(new org.openqa.selenium.Dimension(1440, 900));
        driver.getWindowHandle();
        driver.navigate().to("https://www.saucedemo.com/v1/");
    }
    @AfterMethod
    public void Close_browser() throws InterruptedException {
        Thread.sleep(5000);
        driver.quit();
    }
}
