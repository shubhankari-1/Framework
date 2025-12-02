package StudentPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassNameTestPractice {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/register");
		
		//Fill the form
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys("Shubha");
		driver.findElement(By.id("LastName")).sendKeys("Dash");
		driver.findElement(By.name("Email")).sendKeys("shubha@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Shubha@123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Shubha@123");
		driver.findElement(By.id("register-button")).click();

	}

}
