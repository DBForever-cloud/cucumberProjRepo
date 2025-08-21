package StepDefinitionPackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCartStepDefinition {
	
	WebDriver driver=HooksPackage.HooksSteps.driver;
	WebDriverWait wait;
	@When("user searches for the product {string}")
	public void user_searches_for_the_product(String productName) {
		WebElement searchBox = driver.findElement(By.xpath("(//input[@name='search'])[2]"));
		searchBox.sendKeys(productName, Keys.ENTER);
	}
	@When("user clicks on add to cart if {string} is present")
	public void user_clicks_on_add_to_cart_if_is_present(String proName) {
		wait= new WebDriverWait(driver,Duration.ofSeconds(9));
	    List<WebElement> products = driver.findElements(By.xpath("//div[@class='card-body']"));
	    for(WebElement prod:products) {
	    	try {
		    WebElement productTitleEle=driver.findElement(By.xpath("//div[@class='card-body']//descendant::b"));
		    String productTitle=productTitleEle.getText();
		    if(productTitle.equalsIgnoreCase(proName)) {
			    WebElement cartBtn =driver.findElement(By.xpath("//button[text()=' Add To Cart']"));
                wait.until(ExpectedConditions.elementToBeClickable(cartBtn));
                cartBtn.click();
                break;
		    }
		    
	    	}
	    	catch(StaleElementReferenceException e) {
	    		products=driver.findElements(By.xpath("//div[@class='card-body']"));
	    	}
	    }
	}
	@Then("verify success message {string} is displayed")
	public void verify_success_message_is_displayed(String toastMsg) {
		wait= new WebDriverWait(driver,Duration.ofSeconds(9));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='toast-container']")));
	    WebElement toastCont=driver.findElement(By.xpath("//div[@id='toast-container']"));
	    String toastText=toastCont.getText();
	    System.out.println("Toast Message: "+toastText);
	}

}
