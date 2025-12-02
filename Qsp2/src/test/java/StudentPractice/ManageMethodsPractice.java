package StudentPractice;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ManageMethodsPractice {

	public static void main(String[] args) throws InterruptedException {
		//Open the browser
		WebDriver driver = new FirefoxDriver();  
		
		//maximize the browser window
		driver.manage().window().maximize();
		
		//minimize the browser window
		driver.manage().window().minimize();
		
		//navigate to application
		driver.get("https://demowebshop.tricentis.com/");
		
		//FullScreen the browser
		Thread.sleep(1000);
		driver.manage().window().fullscreen();
		
		//get the size of the webpage
		Dimension size = driver.manage().window().getSize();
		System.out.println(size);
		System.out.println(size.getWidth());
		System.out.println(size.getHeight());
		
		//set the size of the browser window
		driver.manage().window().setSize(new Dimension(50,50));
		
		//Get the position of the browser
		Point location=driver.manage().window().getPosition();
		System.out.println(location);
		System.out.println(location.getX());
		System.out.println(location.getY());
		
		//Set the position of the browser
		Thread.sleep(2000);
		driver.manage().window().setPosition(new Point(200,150));
	}

}
