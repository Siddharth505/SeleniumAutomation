package javatests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Amazon {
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
        driver.get("https://www.amazon.in/");
        System.out.println("Title: " + driver.getTitle());
    }

    @AfterClass(enabled = false)
    public void teardown() {
        if(driver != null) {
            driver.quit();
        }
    }

}
