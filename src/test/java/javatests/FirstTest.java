package javatests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
public class FirstTest {
    WebDriver driver;

    @Parameters("Browser")
    @Test
    public void openGoogle(String LocalBrowser)
    {
        System.out.println("Parameter value is"+ LocalBrowser);
        WebDriver driver = null;
        if (LocalBrowser.contains("Chrome"))
        {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        else if (LocalBrowser.contains("Edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }
        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());
    }

    @AfterClass(enabled = false)
    public void teardown() {
        if(driver != null) {
            driver.quit();
        }
    }

}
