package Tests;

import Pages.ProductPage;
import org.testng.annotations.Test;

import base.BaseTest;

import java.util.Properties;

public class LoginTest extends BaseTest{


	@Test
	public void LoginCredentialsTest() throws InterruptedException {
		loginpage.login(props.getProperty("username"),props.getProperty("password"));
    }




	

}
