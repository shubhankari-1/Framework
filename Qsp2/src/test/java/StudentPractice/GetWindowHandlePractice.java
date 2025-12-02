package StudentPractice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class GetWindowHandlePractice {

	public static void main(String[] args) {
		// Launch the browser
		WebDriver driver = new FirefoxDriver();
		
		//Navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		
		//click on facebook
		driver.findElement(By.linkText("Facebook")).click();
		
		//Get the session ID of parent window
		String parentId = driver.getWindowHandle();
		System.out.println(parentId);
		
		//Get the session ID's for all the open windows
		Set<String> ids = driver.getWindowHandles();
		System.out.println(ids);

	}

}
