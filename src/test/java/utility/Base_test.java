package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;


public class Base_test  {
	
	public static WebDriver driver;
	WebDriverWait wait;
	
	@Parameters("browser")
	@BeforeTest
	public void Launch(String select) {

        System.out.println("========== JENKINS ENVIRONMENT ==========");
        System.out.println("Windows User: " + System.getProperty("user.name"));
        System.out.println("User Home: " + System.getProperty("user.home"));
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("========================================");

        if (select.equalsIgnoreCase("Chrome")) {

            ChromeOptions options = new ChromeOptions();

            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--disable-gpu");
            options.addArguments("--disable-extensions");
            options.addArguments("--no-first-run");

            driver = new ChromeDriver(options);
        }

        else if (select.equalsIgnoreCase("Edge")) {

            EdgeOptions options = new EdgeOptions();

            options.addArguments("--headless");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--disable-extensions");
            options.addArguments("--no-first-run");

            options.addArguments(
                "--user-data-dir=C:\\Jenkins\\EdgeProfile"
            );

            driver = new EdgeDriver(options);
        }

        else {
            throw new IllegalArgumentException(
                "Invalid browser: " + select
            );
        }

        driver.get("https://www.amazon.in/");

        wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        wait.until(ExpectedConditions.titleContains("Amazon"));

        System.out.println("Browser launched successfully in headless mode");
        System.out.println("Page title: " + driver.getTitle());
    }
}