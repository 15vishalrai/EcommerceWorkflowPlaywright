package Tests;

import Pages.ProductPage;
import base.BaseTest;
import org.testng.annotations.Test;

public class ProductiveTest extends BaseTest {

    @Test
    public void AddToCartTest() throws InterruptedException {

        ProductPage productpage = loginpage.login(props.getProperty("username"), props.getProperty("password"));
        productpage.addProduct();
        Thread.sleep(5000);
    }
}
