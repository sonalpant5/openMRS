package mrs_PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_Page {
	
	protected WebDriver driver;
	protected By unametxtbox = By.id("username");
	protected By pwdtxtbox = By.id("password");
	protected By loginbtn = By.xpath("//input[@value='Log In']");
	
	public Login_Page(WebDriver driver) {
		this.driver = driver;
//		if (!driver.getTitle().equals("Login")) {
//			throw new IllegalStateException("This is not a Login Page," + " current page is: " + driver.getTitle());
//		}
	}
	 public void waitForPageToLoad() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.titleContains("Login"));
	    }
	
	public void choosenModule_Page (String moduleName) {
		driver.findElement(By.xpath("//ul[@id='sessionLocation']/li[@id='"+moduleName+"']")).click();
	}
	
	
	public AppointmentSchedulingServices loginValidUser(String userName, String password, String moduleName) {
		driver.findElement(unametxtbox).sendKeys(userName);
		driver.findElement(pwdtxtbox).sendKeys(password);
		choosenModule_Page(moduleName);
		driver.findElement(loginbtn).click();		
		AppointmentSchedulingServices appsch = new AppointmentSchedulingServices(driver);
		appsch.waitForPageToLoad(); // wait for Home page fully loaded
	    return appsch;
		
	}
	

}
