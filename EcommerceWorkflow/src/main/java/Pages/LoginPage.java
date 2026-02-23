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
	
	
	public void EnterUsername(String username) {
		page.locator(user).fill(username);
	}
    public void EnterPassword(String password){
        page.locator(pwd).fill(password);
    }
    public void clickSubmitButton(){
        page.locator(submitBtn).click();
    }

    public ProductPage navigatetoProductPage(){
        return new ProductPage(page);
    }



	
}
