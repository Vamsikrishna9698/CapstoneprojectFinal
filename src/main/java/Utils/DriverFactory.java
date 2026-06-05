package Utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Properties;

public class DriverFactory {
    //Threadlocal for Parallel execution
    public static ThreadLocal<WebDriver> threadLocal = new ThreadLocal<>();

    //Initialize driver
    public WebDriver initBrowser(Properties prop){
        String browser = prop.getProperty("browser");
        System.out.println("Browser is: " + browser);

        if(browser.equalsIgnoreCase("chrome")){
            WebDriverManager.chromedriver().setup();
            threadLocal.set(new ChromeDriver());

        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.chromedriver().setup();
            threadLocal.set(new FirefoxDriver());

        }else {
            System.out.println("Please enter a valid browser name");
        }

        getDriver().get(prop.getProperty("url"));
        return getDriver();
    }

    public static synchronized WebDriver getDriver(){
        return threadLocal.get();
    }

}

