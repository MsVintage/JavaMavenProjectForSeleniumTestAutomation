package testPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BasicSeleniumTest {

    // WebDriver instance shared by test methods
    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Create ChromeDriver with optimized options. Ensure chromedriver is available on PATH
        driver = new ChromeDriver(getOptimizedOptions());
        driver.navigate().to("https://www.google.com");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void checkGooglePageUrl() {
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        Assert.assertEquals(currentUrl, "https://www.google.com/");
    }

    @Test
    public void checkGooglePageTitle() {
        String currentPageTitle = driver.getTitle();
        System.out.println("Current Page Title: " + currentPageTitle);
        Assert.assertEquals(currentPageTitle, "Google");
    }

    public static ChromeOptions getOptimizedOptions() {
        ChromeOptions options = new ChromeOptions();

        // CI/CD-specific stability
        // options.addArguments("--headless"); // enable if you want headless execution
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        // Performance & consistency
        options.addArguments("--disable-extensions");
        options.addArguments("--window-size=1920,1080");

        return options;
    }
}

