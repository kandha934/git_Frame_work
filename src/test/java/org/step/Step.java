package org.step;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.*;
import page.SearchProduct;
import utils.DriverFactory;

public class Step {
	WebDriver driver= DriverFactory.getDriver();
	SearchProduct sc= new SearchProduct(driver);
	@Given("user launch in amazon web page")
	public void user_launch_in_amazon_web_page() {
	  	    sc.openURL();
	    
	}
	@When("user search product")
	public void user_search_product() {
	    sc.searchProduct();
	}
	@Then("verified the product")
	public void verified_the_product() {
	   
	}
}
