package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.DriverFactory;

public class SearchProduct {
	WebDriver driver=DriverFactory.getDriver();
By product=By.xpath("//input[@id='twotabsearchtextbox']");
By searchbtn=By.xpath("//input[@id='nav-search-submit-button']");

public SearchProduct(WebDriver driver) {
	this.driver=driver;
}
public void openURL() {
	driver.get("https://www.amazon.in/");
}
public void searchProduct() {
	driver.findElement(product).sendKeys("laptop");
	driver.findElement(searchbtn).click();
	
}
}
