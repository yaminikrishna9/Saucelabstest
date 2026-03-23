package pageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import testBase.BasePageConstructor;

public class ProductsPage extends BasePageConstructor {
//WebDriver driver;
public ProductsPage(WebDriver driver)
{
	
	super(driver);
	
	
}

@FindBy(xpath="//*[@name='add-to-cart-sauce-labs-bike-light']")
private WebElement itemAddToCart;





public void AddToCart(String product)
{
	String nam=product.toLowerCase().replace(" ", "-");
	String xpat="//*[@name='add-to-cart-"+nam+"']";
	driver.findElement(By.xpath(xpat)).click();
}

public void allitems()
{
	
	List<WebElement>items=driver.findElements(By.xpath("//*[@class='inventory_item_name ']"));
	for(WebElement item:items)
	{
		System.out.println(item.getText());
	}
		
}
}


