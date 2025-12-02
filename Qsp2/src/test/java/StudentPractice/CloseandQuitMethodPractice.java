package StudentPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CloseandQuitMethodPractice {

	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
				WebDriver driver = new FirefoxDriver();
				
				//Navigate to an application
				driver.get("https://demowebshop.tricentis.com/");
				
				//click on facebook
				driver.findElement(By.linkText("Facebook")).click();
				
				//close the parent
				//Thread.sleep(4000);
				//driver.close();
				
				//closed all the windows
				driver.quit();	
	}

}
