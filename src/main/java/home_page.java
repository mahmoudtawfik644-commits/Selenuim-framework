import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class home_page extends page_base{
    By usn=By.id("user-name");
    By ps=By.id("password");
    By btn=By.id("login-button");



    public home_page(WebDriver driver) {
        super(driver);
    }
    public void us(){
        enter_text(usn,"standard_user");
    }
    public void pssword(){
        enter_text(ps,"secret_sauce");
    }
    public void click(){
        btnclick(btn);

    }
    public void ass(){
        assbut(btn);
    }
    public void as(){
        assrurl("https://www.saucedemo.com/inventory.html");
    }


}
