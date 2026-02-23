package Pages;

import com.microsoft.playwright.Page;

public class AddressPage {

    private Page page;

    public AddressPage(Page page){
        this.page = page;
    }

    String firstName = "//input[@id='first-name']";
    String lastName = "//input[@id='last-name']";
    String postalcode = "//input[@id='postal-code']";
    String continueButton = "//input[@id='continue']";

    public checkoutOverviewPage EnterAddress(){
        page.locator(firstName).fill("Vishal");
        page.locator(lastName).fill("rai");
        page.locator(postalcode).fill("110043");
        page.locator(continueButton).click();
        return new checkoutOverviewPage(page);
    }

}
