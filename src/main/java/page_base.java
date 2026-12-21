import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class page_base {
    WebDriver driver;
    public page_base(WebDriver driver){
        this.driver=driver;
    }

    public void enter_text(By elemntloca,String text){
        driver.findElement(elemntloca).sendKeys(text);
    }
    public void add_cart(By elemntloca){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions
                .elementToBeClickable(elemntloca));

        driver.findElement(elemntloca).click();
    }


    public void Remove(By elemntloca){
        driver.findElement(elemntloca).click();
    }
    public void btnclick(By elemntloca){
        driver.findElement(elemntloca).click();
    }
    public void wait(By elemntloca){
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.presenceOfElementLocated(elemntloca));


    }
    public void select_byindex(By elementloca,int index){
        Select select=new Select(driver.findElement(elementloca));
        select.selectByIndex(index);
    }
    public void select_byvaliue(By elementloca,int value){
        Select select=new Select(driver.findElement(elementloca));
        select.selectByIndex(value);
    }
    public void select_byvisble(By elementloca,int visble){
        Select select=new Select(driver.findElement(elementloca));
        select.selectByIndex(visble);
    }

//
//    public void assertElement(By elemntloca) {
//        driver.findElement(elemntloca).click();
//        Assert.assertTrue(driver.findElement(elemntloca).isEnabled(),"Button should be enabled.");
//
//    }
public void assbut(By elemntloca) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    try {
        wait.until(ExpectedConditions.presenceOfElementLocated(elemntloca));

        Assert.assertTrue(driver.findElement(elemntloca).isEnabled(), "Button should be enabled.");

    } catch (org.openqa.selenium.TimeoutException e) {
        Assert.fail("Timed out waiting for element with locator " + elemntloca.toString() + " to be present.", e);
    }
}
    public void assrurl(String expected){
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL,expected);

    }


    public void assrmsg(By msgLocator, String expectedMessage) {
        String actualMessage = driver.findElement(msgLocator).getText();
        Assert.assertNotSame(actualMessage, expectedMessage);
    }



    }
