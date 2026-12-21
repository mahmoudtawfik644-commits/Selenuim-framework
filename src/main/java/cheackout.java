import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class cheackout extends page_base{
   By chek= By.cssSelector(".btn_action") ;

By fn = By.id("first-name");
By ln=By.id("last-name");
By zc=By.id("postal-code");
By ck=By.cssSelector(".btn_primary");
By fs=By.cssSelector(".btn_action");
By msgg=By.className("complete-header");
public void ckk(){
    btnclick(chek);
}
public void enter_fn(){
    enter_text(fn,"mahmoud");
}
public void enter_ln(){
    enter_text(ln,"tawfik");
}

public void enter_zcode(){
    enter_text(zc,"21");

    }
    public void con(){
    btnclick(ck);
    }
public void finish(){
    btnclick(fs);
}



    public cheackout(WebDriver driver) {
        super(driver);
    }
    public void urlc(){
    assrurl("https://www.saucedemo.com/v1/checkout-complete.html");
    }
    public void check_msg(){
    assrmsg(msgg,"THANK YOU FOR YOUR ORDER\n");
    }
}
