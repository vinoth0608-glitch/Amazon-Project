
package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class Base_test {

    public static WebDriver driver;
    public WebDriverWait wait;

    @Parameters("browser")
    @BeforeTest(alwaysRun = true)
    public void Launch(String select) {

        if (select.equalsIgnoreCase("Chrome")) {

            ChromeOptions options = new ChromeOptions();

            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--disable-gpu");
            options.addArguments("--disable-extensions");

            driver = new ChromeDriver(options);
        }

        else if (select.equalsIgnoreCase("Edge")) {

            EdgeOptions options = new EdgeOptions();

            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--no-first-run");
            options.addArguments("--disable-extensions");
            
          

            driver = new EdgeDriver(options);
        }

        else {
            throw new IllegalArgumentException(
                "Invalid browser: " + select
            );
        }

        driver.manage().timeouts()
              .pageLoadTimeout(Duration.ofSeconds(60));

        driver.manage().timeouts()
              .implicitlyWait(Duration.ZERO);

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(30)
        );

        driver.get("https://www.amazon.in/");

        wait.until(d ->
            d.getTitle().contains("Amazon")
        );

        System.out.println("Browser launched successfully");
        System.out.println("Browser: " + select);
        System.out.println("Page title: " + driver.getTitle());
    }

   /* @AfterTest(alwaysRun = true)
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }

        System.out.println("Browser closed successfully");*/
    }

