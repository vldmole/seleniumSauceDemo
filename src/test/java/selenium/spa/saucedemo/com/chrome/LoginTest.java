package selenium.spa.saucedemo.com.chrome;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest extends AbstractTest{
	
	final String url = "https://www.saucedemo.com/"; 
	
	WebElement username;
	WebElement password;
	WebElement btLogin;
	
	@BeforeEach
	protected
	void setup() {
		
		driver.get(url);
		assertTrue(url.equals(driver.getCurrentUrl()));
		
		username = driver.findElement(By.id("user-name"));
		password = driver.findElement(By.id("password"));
		btLogin = driver.findElement(By.id("login-button"));
	}
	
	@Test
	@Order(1)
	void validateLoginBasicElements() {
		
		assertNotNull(username);
		assertTrue(username.isEnabled());
		assertTrue(username.isDisplayed());
		assertTrue("Username".equals(username.getAttribute("placeholder")));
		
		assertNotNull(password);
		assertTrue(password.isEnabled());
		assertTrue(password.isDisplayed());
		assertTrue("Password".equals(password.getAttribute("placeholder")));
		
		assertNotNull(btLogin);
		assertTrue(btLogin.isEnabled());
		assertTrue(btLogin.isDisplayed());
		assertTrue("Login".equals(btLogin.getAttribute("value")));
	}
	
	@Test
	@Order(2)
	void loginNormalFlowTest() {
		
		username.sendKeys("standard_user");
		password.sendKeys("secret_sauce");
		btLogin.click();
		
		boolean formIsHidden = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("login-box")));

		assertTrue(formIsHidden, "The login form should be hidden after clicking 'login'.");
	}
	
	
	@Test
	@Order(3)
	void loginExceptionFlowAllBlankTest() {
		
		username.sendKeys("");
		password.sendKeys("");
		
		btLogin.click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		var errorButton = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.className("error-button"))
		);
		assertNotNull(errorButton,  "The error button should be visible.");
	}
	
	@Test
	@Order(4)
	void loginExceptionFlowBlankPasswordTest() {
		
		username.sendKeys("standard_user");
		password.sendKeys("");
		
		btLogin.click();
		
		var wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		var errorButton = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.className("error-button"))
		);
		assertNotNull(errorButton,  "The error button should be visible.");
	}
	
	@Test
	@Order(5)
	void loginExceptionFlowAllUsernameTest() {
		
		username.sendKeys("");
		password.sendKeys("secret_sauce");
		
		btLogin.click();
		
		var wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		var errorButton = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.className("error-button"))
		);
		assertNotNull(errorButton,  "The error button should be visible.");
	}
}
