package StudentPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NameLocaterTestcasePractice {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(15000);
		driver.findElement(By.name("username")).sendKeys("shubha");
		driver.findElement(By.name("password")).sendKeys("s@123");
		

	}

}
