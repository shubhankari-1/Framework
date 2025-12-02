package StudentPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {

	public static void main(String[] args) {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		//navigate to an application
		driver.get("https://www.youtube.com/");
	}

}
