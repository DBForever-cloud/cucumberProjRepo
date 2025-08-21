package StepDefinitionPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinition {
	
	WebDriver driver= HooksPackage.HooksSteps.driver; 
	WebDriverWait wait;

	@Given("user is on the login page")
	public void user_is_on_the_login_page() {
		driver.get("https://rahulshettyacademy.com/client/");
	    
	}
	@When("user enters the {string} and {string}")
	public void user_enters_the_and(String username, String password) {
	   driver.findElement(By.id("userEmail")).sendKeys(username); 
	   driver.findElement(By.id("userPassword")).sendKeys(password);
	}
	@And("clicks on the login button")
	public void clicks_on_the_login_button() {
	    driver.findElement(By.cssSelector("input#login")).click();
	}
	@Then("the my account page is displayed")
	public void the_my_account_page_is_displayed() {
	  boolean textDisplayStatus=driver.findElement(By.xpath("//p[text()='Automation Practice']")).isDisplayed();
	  Assert.assertEquals(textDisplayStatus, true);
	}
	
	@And("the user logs out")
	public void the_user_logs_out() {
		wait= new WebDriverWait(driver,Duration.ofSeconds(9));
		try {
			WebElement logoutBtn = driver.findElement(By.xpath("//i[@class='fa fa-sign-out']"));
	        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn));
		    logoutBtn.click();		
		}
		catch(StaleElementReferenceException e){
			driver.findElement(By.xpath("//i[@class='fa fa-sign-out']")).click();
		}
		
	    
	}

}
