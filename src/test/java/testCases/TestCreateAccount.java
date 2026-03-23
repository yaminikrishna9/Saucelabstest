package testCases;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.ProductsPage;
import pageObjects.Signup;
import utilities.ExcelData;

public class TestCreateAccount extends BaseClass {



@Test(dataProvider="xceldata" ,dataProviderClass=ExcelData.class)
public void CreateAcc(String a, String b)
{
	
Signup sp=new Signup(driver);
sp.enteruname(a);
sp.enterpass(b);
sp.clkcreate();
ProductsPage pp=new ProductsPage(driver);
pp.AddToCart("Sauce Labs Bike Light");
pp.allitems();

}


	
	
	
	
	
	
}
