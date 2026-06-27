package testPackage;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class BasicSeleniumTest {

    @Test
     public void testExample(){
        //Test Implementation
        // TestNG >> Test Suite >> Test >> Test Class >> Test Method
        WebDriver driver;
        driver = new ChromeDriver(getOptimizedOptions());
        driver.navigate().to("http://www.google.com");
        driver.quit();
        //ChromeOptions options = new ChromeOptions(); لو عندي كروم بس ف الشركة ده احسن عشان في ميثود اكتر من ويب درايفر بس
       // driver.navigate().to("https://www.google.com"); = driver.get(); بيعملو اكسيكيوشن لنفس سطر الكرد

     }

    public static @NonNull ChromeOptions getOptimizedOptions() {
    ChromeOptions options = new ChromeOptions();

    // Essential execution mode
//     options.addArguments("--headless");

    // CI/CD-specific stability
    options.addArguments("--no-sandbox");
    options.addArguments("--disable-dev-shm-usage");

    // Performance & consistency
    options.addArguments("--disable-extensions");
    options.addArguments("--window-size=1920,1080");

    return options;
   }
}
