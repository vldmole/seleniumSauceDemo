package selenium.spa.saucedemo.com.chrome;

import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public abstract class AbstractTest {

	protected static final WebDriver driver;
	protected static final Actions action;
	protected static final WebDriverWait wait;

	
	
	static {
	
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.setAcceptInsecureCerts(true); 
        options.addArguments("--ignore-certificate-errors");
        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        
        enum Permission { DEFAULT, ALLOW, BLOCK};
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", Permission.BLOCK);
        prefs.put("profile.default_content_setting_values.geolocation", Permission.BLOCK);
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        
        driver  = new ChromeDriver(options);
        action 	= new Actions(driver);
        wait    = new WebDriverWait(driver, Duration.ofSeconds(5));
	}
    
    @BeforeEach
	void login() {
		
		new LoginLogout().doLogin();
	}

    @AfterAll
    static void teardown() {
       driver.quit();
    }
}
