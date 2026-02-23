package Tests;

import Pages.*;
import base.BaseTest;
import org.testng.annotations.Test;

public class CheckoutOverviewTest extends BaseTest {

    @Test
    public void CheckoutTest() throws InterruptedException {
        ProductPage productPage = loginpage.login(props.getProperty("username"), props.getProperty("password"));
        CartPage cartPage = productPage.addProduct();
        CheckoutPage checkoutPage = cartPage.clickCartButton();
        AddressPage addressPage = checkoutPage.clickCheckout();
        checkoutOverviewPage checkoutOverviewPage = addressPage.EnterAddress();
        checkoutOverviewPage.clickFinishButton();
        checkoutOverviewPage.verifyOrderConfirmationMessage();
        LogutPage logutPage = checkoutOverviewPage.openLogoutMenu();
        logutPage.ClickLogout();




    }
}
