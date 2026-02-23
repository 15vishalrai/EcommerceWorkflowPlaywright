package Pages;

import com.microsoft.playwright.Page;

public class ProductPage {

    private Page page;

    public ProductPage(Page page){
        this.page = page;
    }

    String inventoryItem = "//button[@data-test='add-to-cart-sauce-labs-backpack']";

  public CartPage addProduct(){
      page.locator(inventoryItem).click();
      return new CartPage(page);
  }




}
