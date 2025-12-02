package StudentPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SwitchTab {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		
		//Navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		
		//click on facebook
		driver.findElement(By.linkText("Facebook")).click();
		
		driver.findElement(By.id("email")).sendKeys("shubha@gmail.com");
		driver.findElement(By.id("passl")).sendKeys("Shubha@123");

	}

}
