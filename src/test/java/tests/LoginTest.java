package tests;

import pages.LoginPage;
import org.testng.annotations.Test;
import base.LaunchBase;

import org.testng.Assert;
import org.testng.annotations.Listeners;

@Listeners(listeners.Listeners.class)
public class LoginTest extends LaunchBase {

	@Test
	public void testLogin() {
		LoginPage log = new LoginPage(d);
		log.enterUsername("Admin");
		log.enterPass("admin123");
		log.loginClick();

		System.out.println("title of the page is: " + d.getTitle());

	}

	@Test
	public void testInvalidLog() {
		LoginPage log = new LoginPage(d);
		log.enterUsername("Admin");
		log.enterPass("eufiu8");
		log.loginClick();
     
		Assert.assertEquals(d.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");

	}

	@Test(enabled = false)
	public void testSkipped() {
		LoginPage log = new LoginPage(d);
		log.enterUsername("Admin");
		log.enterPass("admin123");
		log.loginClick();

	}

}
