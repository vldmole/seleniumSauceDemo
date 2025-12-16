package selenium.spa.saucedemo.com.chrome;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ShoppingTest extends AbstractTest {
	
	
	private void waitUntil(By by) {
		
		wait.until(
			ExpectedConditions.presenceOfElementLocated(by)
		);
	}
	
	@Test
	void addToCartTest() {
		
		new LoginLogout().doLogin();
		
		int quantityBefore = 0;
		var badgeList = driver.findElements(By.cssSelector(".shopping_cart_badge"));
		if(badgeList.size()>0) {
			quantityBefore = Integer.parseInt(badgeList.get(0).getText());
		}
		
		By by = By.cssSelector("[id*='add-to-cart-sauce-labs']");
		waitUntil(by);
		
		var list = driver.findElements(by);
		assertTrue(list.size()>0);
		
		int idx = ((int)Math.random()*100_000) % list.size();
		var item = list.get(idx);
	
		action.moveToElement(item).click().perform();
		
		badgeList = driver.findElements(By.cssSelector(".shopping_cart_badge"));
		assertTrue(badgeList.size()>0);
		int quantityAfter = Integer.parseInt(badgeList.get(0).getText());
		assertTrue(quantityAfter - quantityBefore == 1);
	}

}
