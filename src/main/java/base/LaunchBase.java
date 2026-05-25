package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class LaunchBase {
	
	protected WebDriver d;
	
@BeforeMethod	
   public void launch() {
	   d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
   }
	
   @AfterMethod
   public void teardown() {
	   if(d!=null) {
		   d.quit();
	   }
   }

}
