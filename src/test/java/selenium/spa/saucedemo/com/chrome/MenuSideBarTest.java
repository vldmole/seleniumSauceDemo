package selenium.spa.saucedemo.com.chrome;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MenuSideBarTest extends AbstractTest {

	@BeforeEach
	void login() {
		
		new LoginLogout().doLogin();
	}
	
	private void openMenuSideBar() {
		
		var menu = driver.findElement(By.cssSelector("#react-burger-menu-btn"));
		assertNotNull(menu);
		assertTrue(menu.isDisplayed());
		
		action.moveToElement(menu).click().perform();
	}
	
	private void clickMenuSideBarOption(String cssSelector) {
		
		var logoutOpt = wait.until(
				ExpectedConditions.elementToBeClickable(By.cssSelector(cssSelector))
		);
		assertNotNull(logoutOpt);
		assertTrue(logoutOpt.isDisplayed());
		action.contextClick(logoutOpt).click().perform();
	}
	
	private void waitUntilNavigationTo(String cssSelector) {
		
		wait.until(
			ExpectedConditions.presenceOfElementLocated(By.cssSelector(cssSelector))
		);
	}
	
	private void waitUntilHide(String cssSelector) {
		wait.until(
			ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(cssSelector))
		);
	}
	
	@Test
	public void menuAboutTest() {
	
		openMenuSideBar();
		clickMenuSideBarOption("#about_sidebar_link");
		waitUntilNavigationTo("h1.MuiTypography-root");
	}
	
	@Test
	public void menuLogoutTest() {
		
		openMenuSideBar();
		clickMenuSideBarOption("#logout_sidebar_link");
		waitUntilNavigationTo("#login-button");
	}
	
	@Test
	public void menuHideSideBarTest() {
		
		openMenuSideBar();
		clickMenuSideBarOption("#react-burger-cross-btn");
		waitUntilHide(".bm-item-list");
	}
	
	@Test
	public void menuLogoutTest0() {
		

		var menu = driver.findElement(By.cssSelector("#react-burger-menu-btn"));
		assertNotNull(menu);
		assertTrue(menu.isDisplayed());
		
		action.moveToElement(menu).click().perform();
	
		
		var logoutOpt = wait.until(
				ExpectedConditions.elementToBeClickable(By.cssSelector("#logout_sidebar_link"))
		);
		assertNotNull(logoutOpt);
		assertTrue(logoutOpt.isDisplayed());
		action.contextClick(logoutOpt).click().perform();
			
		By btnLoginLocator = By.cssSelector("#login-button");
		wait.until(
			ExpectedConditions.presenceOfElementLocated(btnLoginLocator)
		);
	}
}
