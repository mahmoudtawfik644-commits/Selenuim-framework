import org.testng.annotations.Test;

public class add_card extends test_bese {

    home_page hm;
    product_page pd;

    @Test
    public void test() {

        hm = new home_page(driver);

        hm.us();
        hm.pssword();
        hm.click();

        pd = new product_page(driver);

        pd.w();

        pd.pay1();
        pd.pay2();
        pd.pay3();

        pd.cd();
        pd.delete();
    }
}
