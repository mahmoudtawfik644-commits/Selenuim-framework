import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class logout extends page_base{

   By bt= By.cssSelector("#menu_button_container > div > div:nth-child(3) > div > button");
   By lout=By.id("logout_sidebar_link");
   public void menu(){
       btnclick(bt);

   }
public void logoutb(){
       btnclick(lout);
}

public void churl(){
    assrurl("https://www.saucedemo.com/v1/index.html");
}



    public logout(WebDriver driver) {
        super(driver);
    }
}
