package testCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BaseClass {
 WebDriver driver;
 
 @BeforeClass
 @Parameters({"os","browser"})
	public void setUp(String os, String br) throws IOException, URISyntaxException
	{
	 Properties prop=new Properties();
	 FileInputStream f=new FileInputStream("C:\\Aparna\\com.project1.artifact1\\src\\test\\resources\\prop.properties");
		prop.load(f);
		String environment=prop.getProperty("env");
	if(environment.equalsIgnoreCase("remote"))
	{
		DesiredCapabilities cp=new DesiredCapabilities();
		if(os.equalsIgnoreCase("windows"))
		{
		cp.setPlatform(Platform.WIN11);
		}
		else if(os.equalsIgnoreCase("mac"))
		{
			cp.setPlatform(Platform.MAC);
		}
		else if(os.equalsIgnoreCase("linux"))
		{
			cp.setPlatform(Platform.LINUX);
		}
		else
			{
			System.out.println("undefined");
			
		return;
			}
	
	switch(br)
	{
	case "chrome":cp.setBrowserName("chrome");break;
	case "firefox":cp.setBrowserName("firefox");break;
	case "edge":cp.setBrowserName("MicrosoftEdge");break;
	default:System.out.println("invalid browser");
	return;
	}
	//driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),cp);
	driver = new RemoteWebDriver(new URI("http://localhost:4444").toURL(), cp);
	}
	if(environment.equalsIgnoreCase("local"))	
	{
		
	 switch(br)
		{
		case "chrome":driver=new ChromeDriver();break;
		case "firefox":driver=new FirefoxDriver();break;
		case "edge":driver=new EdgeDriver(); break;
		default: System.out.println("invalid driver");return;
		}
	}
		
		
		//prop.getProperty(url);
		//prop.load("C:\Aparna\com.project1.artifact1\src\test\resources\prop.properties");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
	}
 @AfterClass
 public void tearDown()
 {
 	//driver.quit();
 }
}
