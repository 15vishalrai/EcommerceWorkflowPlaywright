package Pages;

import com.microsoft.playwright.Page;

public class CheckoutPage {
   private Page page;

   public CheckoutPage(Page page){
       this.page = page;
   }

   String checkoutButton = "//button[text()='Checkout']";

   public AddressPage clickCheckout(){
       page.locator(checkoutButton).click();
       return new AddressPage(page);
   }

}
