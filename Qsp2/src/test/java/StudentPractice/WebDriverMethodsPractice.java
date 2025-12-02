package StudentPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethodsPractice {

	public static void main(String[] args) {
		// Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Navigate to an application
		driver.get("https://www.youtube.com/");
		
		//get title of the page
		System.out.println(driver.getTitle());
		
		//get the url of the page
		System.out.println(driver.getCurrentUrl());
		
		//get source code
		System.out.println(driver.getPageSource());
	}

}
