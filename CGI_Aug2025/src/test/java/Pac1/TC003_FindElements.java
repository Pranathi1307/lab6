package Pac1;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
 
import io.github.bonigarcia.wdm.WebDriverManager;
 

public class TC003_FindElements {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		List<WebElement> alllinks=driver.findElements(By.tagName("a"));
		System.out.println("Total links:"+alllinks.size());
		for(WebElement link:alllinks)
		{
			System.out.println("The link is:"+link.getText());
		}
	}
 

}

