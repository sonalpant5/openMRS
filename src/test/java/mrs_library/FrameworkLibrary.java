package mrs_library;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;

public class FrameworkLibrary {
	protected WebDriver driver; 
	protected Properties prop = new Properties();

	@BeforeClass
	public void setUP()
	{
		readPropertyFile("mrs_global.properties");
		String browsertype = prop.getProperty("browsertype");
		//  System.out.println("environment: " + environment);
		//  System.out.println("browsertype: " + browsertype);

		switch(prop.getProperty("browsertype").toLowerCase()) {
		case "chrome":
			driver =  new ChromeDriver();
			break;

		case "firefox":
			driver = new FirefoxDriver();
			break;

		default:
			throw new IllegalArgumentException(prop.getProperty("Unsupported Browser" +browsertype));

		}
		switch(prop.getProperty("environment").toLowerCase()){

		case "qa":
			readPropertyFile("mrs_qa.properties");
			break;

		case "dev":
			readPropertyFile("mrs_dev.properties");
			break;

		default:
			throw new IllegalArgumentException("Unsupported environment: "+prop.getProperty("environment"));
		}

		launchApplication(prop.getProperty("admin_url"));

	}



	public void readPropertyFile(String filename)
	{

		String propertyFilePath = System.getProperty("user.dir")+"\\config\\"+ filename;
		try (FileInputStream inputStream = new FileInputStream(propertyFilePath)) {     
			prop.load(inputStream);
		} catch (IOException e) {
			System.err.println("Error reading the properties file: " + e.getMessage());
		}
	}
	public void launchApplication(String url)
	{
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

	}
//	@SuppressWarnings("deprecation")
//	@AfterClass
//	public void tearDown() throws Exception
//	{
//		driver.close();
//		Runtime.getRuntime().exec("taskkill /F /IM chromeDriver.exe");
//		Runtime.getRuntime().exec("taskkill /F /IM chrome.exe");
//	}	

}

