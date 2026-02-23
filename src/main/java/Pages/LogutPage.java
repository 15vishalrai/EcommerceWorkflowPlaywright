package Pages;

import com.microsoft.playwright.Page;

public class LogutPage {

    private Page page;

    public LogutPage(Page page){
        this.page =page;
    }

    String OpenMenuButton = "//button[text()='Open Menu']";
    String LogoutButton = "//a[text()='Logout']";

    public void ClickLogout(){
        page.locator(OpenMenuButton).click();
        page.locator(LogoutButton).click();
    }
}
