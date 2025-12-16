package guiTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ModernSeleniumTest {
	
    public static void main(String[] args) {
        // This line handles everything: download, setup, and configuration
        WebDriverManager.chromedriver().setup(); 

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        // ... rest of your test ...
        driver.quit();
    }
}