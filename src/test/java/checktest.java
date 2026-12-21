import org.testng.annotations.Test;

public class checktest extends test_bese{
    home_page hm;
    product_page pd;
    cheackout cout;
    @Test
    public void test() throws InterruptedException {
        hm=new home_page(driver);
        hm.us();
        hm.pssword();
        hm.click();
        pd=new product_page(driver);
        pd.pay1();
        pd.pay2();
        pd.pay3();
        pd.cd();
        Thread.sleep(45);
        pd.delete();
        cout=new cheackout(driver);
        cout.ckk();
        cout.enter_fn();
        cout.enter_ln();
        cout.enter_zcode();
        cout.con();
        Thread.sleep(50);
        cout.finish();
        Thread.sleep(50);
        cout.urlc();
        cout.check_msg();
    }
}
