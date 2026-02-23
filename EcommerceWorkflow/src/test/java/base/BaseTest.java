package base;

import Pages.LoginPage;
import Pages.ProductPage;
import com.microsoft.playwright.Page;
import factory.PlaywrightFactory;
import org.testng.annotations.*;

import java.util.Properties;

public class BaseTest {

    PlaywrightFactory pf;
   protected Properties props;
    Page page;

    public LoginPage loginpage;
    public ProductPage productPage;

    @BeforeMethod
    @Parameters({"browser"})
    public void setup (String browserName) {
        System.out.println("Starting Setup...");
        pf = new PlaywrightFactory();

        props = pf.initProps();

        System.out.println(props.getProperty("username"));
        System.out.println(props.get("password"));


        if (browserName != null) {
            props.setProperty("browser", browserName);
        }
        System.out.println(props.getProperty("browser"));
        page = pf.initBrowser(props);

        loginpage = new LoginPage(page);

    }

    @AfterMethod
    public void teraDown() {
        PlaywrightFactory.getPage().close();
        PlaywrightFactory.getBrowser().close();
        PlaywrightFactory.getplaywright().close();

    }
}