package selenium.spa.saucedemo.com.chrome;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginLogout extends AbstractTest{
	
	public final String urlLogin = "https://www.saucedemo.com/";
	
	public final WebElement username;
	public final WebElement password;
	public final WebElement btLogin;
	
	public LoginLogout() {
		
		super();
		
		driver.get(urlLogin);
		assertTrue(urlLogin.equals(driver.getCurrentUrl()));
		
		username = driver.findElement(By.id("user-name"));
		password = driver.findElement(By.id("password"));
		btLogin = driver.findElement(By.id("login-button"));
		
		assertNotNull(username);
		assertNotNull(password);
		assertNotNull(btLogin);
	}
	
	public void doLogin() {
		
		username.sendKeys("standard_user");
		password.sendKeys("secret_sauce");
		btLogin.click();
		
		wait.until( ExpectedConditions.invisibilityOfElementLocated(By.className("login-box")) );
	}
	
	public void doLogout() {
		
	}
}
