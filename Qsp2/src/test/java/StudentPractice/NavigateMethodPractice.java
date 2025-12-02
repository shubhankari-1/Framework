package StudentPractice;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class NavigateMethodPractice {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		
		//Open browser
		WebDriver driver = new FirefoxDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.navigate().to("https://www.flipkart.com/");
		
		//Navigate to an application user to(URL url)
		driver.navigate().to(new URL("https://www.flipkart.com/"));
		
		//Backward,forward and refresh
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.navigate().refresh();

	}

}
