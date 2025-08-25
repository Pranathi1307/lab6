package Pac1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class sample {
    public static void main(String[] args) {
        
    	WebDriverManager.chromedriver().setup();
    	WebDriver driver=new ChromeDriver(); 
        
        // Open the website
        driver.get("https://tutorialsninja.com/demo/index/php?");
        
        // Click on My Account -> Register
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Register")).click();

        String firstName = "Sa";  
        String lastName = "P";    

        if(firstName.length() < 2 || firstName.length() > 32) {
            System.out.println("Invalid First Name length!");
            firstName = "sai";
        }
        driver.findElement(By.id("input-firstname")).sendKeys(firstName);

        if(lastName.length() < 2 || lastName.length() > 32) {
            System.out.println("Invalid Last Name length!");
            lastName = "pranathi";
        }
        driver.findElement(By.id("input-lastname")).sendKeys(lastName);

        driver.findElement(By.id("input-email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("input-telephone")).sendKeys("9876543210");
        driver.findElement(By.id("input-password")).sendKeys("Test@123");
        driver.findElement(By.id("input-confirm")).sendKeys("Test@123");

        driver.findElement(By.xpath("//input[@name='newsletter' and @value='1']")).click();

        driver.findElement(By.name("agree")).click();

        driver.findElement(By.xpath("//input[@value='Continue']")).click();

        WebElement successMsg = driver.findElement(By.xpath("//h1[text()='Your Account Has Been Created!']"));

        System.out.println("✅ Success Message: " + successMsg.getText());

        // Click on 'Continue'
        driver.findElement(By.xpath("//a[text()='Continue']")).click();

        // Click on 'View your order history' under 'My Orders'
        driver.findElement(By.linkText("View your order history")).click();
        System.out.println("✅ Navigated to Order History page");

 
    }
}
