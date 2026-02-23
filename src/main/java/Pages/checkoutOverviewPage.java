package Pages;

import com.microsoft.playwright.Page;
import org.testng.Assert;

public class checkoutOverviewPage {

    private Page page;
    public checkoutOverviewPage(Page page){
        this.page =page;
    }

    String finishButton = "//button[@id='finish']";
    String confirmationMessage="//h2[text()='Thank you for your order!']";


    public void clickFinishButton(){
        page.locator(finishButton).click();
    }

    public void verifyOrderConfirmationMessage(){
        String finalConfirmationMessage = page.locator(confirmationMessage).textContent();
        System.out.println("checking confirmation");
        Assert.assertEquals("Thank you for your order!",finalConfirmationMessage);
    }

    public LogutPage openLogoutMenu(){

        return new LogutPage(page);
    }

}
