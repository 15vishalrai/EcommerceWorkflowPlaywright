package factory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {

	public Properties prop;
	
	public static ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<>();
	public static ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
	public static ThreadLocal<BrowserContext> tlcontext = new ThreadLocal<>();
	public static ThreadLocal<Page> tlpage = new ThreadLocal<>();
	
	
	public static Playwright getplaywright() {
		return tlPlaywright.get();
	}
	public static Browser getBrowser() {
		return tlBrowser.get();
	}
	
	public static BrowserContext getcontext() {
		return tlcontext.get();
	}
	
	public static Page getPage() {
		return tlpage.get();
	}
	
	public Page initBrowser(Properties prop) {
		
		String browserName = prop.getProperty("browser").toLowerCase();

        tlPlaywright.set(Playwright.create());
		
		switch(browserName) {
		case "chromium":
			tlBrowser.set(getplaywright().chromium().launch(new LaunchOptions().setHeadless(false)));
			break;
			
		case "firefox":
			tlBrowser.set(getplaywright().firefox().launch(new LaunchOptions().setHeadless(false)));
			break;

            default:
			System.out.println("Invalid Browser");
			
			}
		tlcontext.set(getBrowser().newContext());
		tlpage.set(getcontext().newPage());
		getPage().navigate(prop.getProperty("url"));
		
		
		
		return getPage();
		
	}
	
	public Properties initProps() {
		
		try {
			FileInputStream fis = new FileInputStream("src/test/java/resources/config.properties");
			prop = new Properties();
			prop.load(fis);
		}catch(IOException e){
           e.printStackTrace();
		}
		return prop;
		
	}
}
