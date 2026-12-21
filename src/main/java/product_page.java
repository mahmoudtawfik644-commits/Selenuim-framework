import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class product_page extends page_base{
    By add1 = By.id("add-to-cart-sauce-labs-backpack");

    By add2 = By.id("add-to-cart-sauce-labs-bike-light");

    By add3 = By.id("add-to-cart-sauce-labs-fleece-jacket");
By car=By.className("shopping_cart_link");
By rem=By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[3]/div[2]/div[2]/button");
By rem2=By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[4]/div[2]/div[2]/button");

public void pay1(){
    add_cart(add1);

}
public void b1(){
    assbut(add1);
}
public void pay2(){
       add_cart(add2);
    }

    public void w() {
        wait(add1);
    }
    public void cd(){
    btnclick(car);
    }

    public void delete(){
    Remove(rem);

    }
    public void pay3(){
    add_cart(add3);
    }
    public void delete2(){
        Remove(rem2);

    }

    public product_page(WebDriver driver) {
        super(driver);
    }
}
