package HooksPackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksSteps {
	public static WebDriver driver;
	
	@Before
	public void setup() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	}

	@After
	public void tearDown() {
	driver.quit();
	}
}
