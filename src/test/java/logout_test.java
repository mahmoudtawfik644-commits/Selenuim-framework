import org.testng.annotations.Test;

public class logout_test extends test_bese{
    home_page hm;
    logout lg;
    @Test
    public void test() throws InterruptedException {
        hm=new home_page(driver);
        hm.us();
        hm.pssword();
        hm.click();
        lg=new logout(driver);
        lg.menu();
        Thread.sleep(20);
        lg.logoutb();
        lg.churl();
    }
}
