package base;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
    public static WebDriver driver;

    public static void setup() {
    	System.out.println("Inside setup()");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        waitForPageLoad(driver);
    }

    public static void tearDown() {
    	System.out.println("Inside tearDown");
        driver.quit();
    }
    
    public static void waitForPageLoad(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Wait until document.readyState is 'complete'
        for (int i = 0; i < 20; i++) { // max 20 attempts
            try {
                Thread.sleep(500); // wait 0.5 seconds each attempt
                String state = js.executeScript("return document.readyState").toString();
                if (state.equals("complete")) {
                	System.out.println("page is loaded: "+i);
                    break; // page is fully loaded
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
