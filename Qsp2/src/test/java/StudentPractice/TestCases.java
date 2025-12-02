package StudentPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCases {

	public static void main(String[] args) {
		
				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.get("https://www.actitime.com/free-online-trial");
				
				driver.findElement(By.id("FirstName")).sendKeys("Shubha");
				driver.findElement(By.id("LastName")).sendKeys("Dash");
				driver.findElement(By.id("Email")).sendKeys("abc@gmail.com");
				driver.findElement(By.id("Company")).sendKeys("abc");

	}

}
