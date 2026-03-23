package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import testBase.BasePageConstructor;

public class Signup extends BasePageConstructor{
//	WebDriver driver;
	
	public Signup(WebDriver driver)
	{
	super(driver);
	}
	
	@FindBy(xpath="//*[@id='user-name']")
	private WebElement txtuname;
	
	@FindBy(xpath="//*[@id='password']")
	private WebElement txtpass;
	@FindBy(xpath="//a[@href='/account/register' and text()='Sign up']")
	private WebElement lnkSignup;
	
	@FindBy(xpath="//*[@name='customer[first_name]']")
	private WebElement txtFirstname;
	
	@FindBy(xpath="//*[@name='customer[last_name]']")
	private WebElement txtLastname;
	
	@FindBy(xpath="//*[@name='customer[email]']")
	private WebElement txtemail;
	
	@FindBy(xpath="//*[@name='customer[password]']")
	private WebElement txtpassword;
	
	@FindBy(xpath="//*[@name='login-button']")
	private WebElement btnlogin;
	
	public void clksignuplnk()
	{
	lnkSignup.click();
	}
	
	public void setfname(String fname)
	{
		txtFirstname.sendKeys(fname);
	}
	
	
	public void setlname(String lname)
	{
		txtLastname.sendKeys(lname);
	}
	
	
	public void setemail(String email)
	{
	txtemail.sendKeys(email);
	}
	
	
	
	public void clkcreate()
	{
		btnlogin.click();
	}
	
	
	
	
	public void enteruname(String user)
	{
		txtuname.sendKeys(user);
	}
	public void enterpass(String pass)
	{
		txtpass.sendKeys(pass);
	}
	
	
	
	
	
	
	
	
		 
		
	 

}
