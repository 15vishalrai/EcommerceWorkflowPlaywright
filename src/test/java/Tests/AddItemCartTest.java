package Tests;

import Pages.CartPage;
import Pages.ProductPage;
import base.BaseTest;
import org.testng.annotations.Test;

public class AddItemCartTest extends BaseTest {

    @Test
    public void AddToCartTest() throws InterruptedException {
        ProductPage productPage = loginpage.login(props.getProperty("username"), props.getProperty("password"));
        CartPage cartPage = productPage.addProduct();
        cartPage.clickCartButton();

        Thread.sleep(5000);
    }

}
