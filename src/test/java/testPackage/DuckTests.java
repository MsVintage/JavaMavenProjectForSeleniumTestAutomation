package testPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static demo.BasicSeleniumTest.getOptimizedOptions;

public class DuckTests {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver(getOptimizedOptions());
        driver.navigate().to("https://duckduckgo.com");
    }

    @Test
    public void checkDuckPageTitle() {
        String actualTitle = driver.getTitle();
        System.out.println("Actual Title: " + actualTitle);
        Assert.assertEquals(actualTitle, "Google");
        // هنا الاختبار هيفشل طبيعي لأن العنوان مش "Google"
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
