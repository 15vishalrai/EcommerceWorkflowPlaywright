package Pages;

import com.microsoft.playwright.Page;

public class CartPage {
    private Page page;
    public CartPage(Page page){
        this.page = page;
    }

    String cartButton = "//a[@class='shopping_cart_link']";

    public CheckoutPage clickCartButton(){
        page.locator(cartButton).click();
        return new CheckoutPage(page);


    }
}
