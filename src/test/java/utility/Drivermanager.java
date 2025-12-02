package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Drivermanager {
private static WebDriver driver;
	
	public static WebDriver getDriver() {
		
		if (driver==null) {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--start-maximized");
		driver=new ChromeDriver(options);
//		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));	
		}
		return driver;
		
	}
	public static void closeDriver() {
		if (driver!=null) {
			try {
			driver.close();
			}catch(Exception ignored) 
			{
				
			}
			driver=null;
		}

	}
}
