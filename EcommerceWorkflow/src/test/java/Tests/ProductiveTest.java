package Tests;

import base.BaseTest;
import org.testng.annotations.Test;

public class ProductiveTest extends BaseTest {

    @Test
    public void addItemToCart(){
        productPage.selectProduct();
    }
}
