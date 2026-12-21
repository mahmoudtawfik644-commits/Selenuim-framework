import org.testng.annotations.Test;

public class home_test extends test_bese{
home_page hm;
@Test
public void test(){
    hm=new home_page(driver);
    hm.us();
    hm.pssword();
    hm.ass();
    hm.click();
hm.as();


}

}
