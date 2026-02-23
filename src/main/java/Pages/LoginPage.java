package Pages;

import com.microsoft.playwright.Page;

public class LoginPage   {
	
	private Page page;  //this wil be used for locators
	
	public LoginPage(Page page) {
		this.page = page;
	}
	
	String user = "//input[@placeholder='Username']";
    String pwd = "//input[@placeholder='Password']";
    String submitBtn = "//input[@type='submit']";

    public ProductPage login(String username, String password){
        page.locator(user).fill(username);
        page.locator(pwd).fill(password);
        page.locator(submitBtn).click();
        return new ProductPage(page);
    }

}
