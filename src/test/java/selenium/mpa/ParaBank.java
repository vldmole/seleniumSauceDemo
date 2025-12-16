package selenium.mpa;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.openqa.selenium.support.events.WebDriverListener;

public class ParaBank {

	/*
	@Test
	void loginNormalFlowListenerTest() {
		
		var navListener = new WebDriverListener() {

		    public void beforeAnyCall(Object target, Method method, Object[] args) {
		       // assertTrue(method.getName().startsWith("navigate"));
		        System.out.println(target);
		    }

		    public void beforeNavigateTo(String urlDest, WebDriver driver) {
		       // assertFalse(url.equals(urlDest));
		        System.out.println(urlDest);
		    }
		    
		};
		
		driver = new EventFiringDecorator<>(navListener).decorate(driver);
		driver.get(url);
		assertTrue(url.equals(driver.getCurrentUrl()));
		
		var username = driver.findElement(By.id("user-name"));
		var password = driver.findElement(By.id("password"));
		var btLogin = driver.findElement(By.id("login-button"));
		
		username.sendKeys("standard_user");
		password.sendKeys("secret_sauce");
		btLogin.click();
		
	}
	*/
}
