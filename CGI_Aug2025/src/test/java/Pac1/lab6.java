package Pac1;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class lab6 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?");
		
		driver.findElement(By.linkText("Components")).click();
		driver.findElement(By.linkText("Monitors (2)")).click();
		
		Select showdropdown = new Select(driver.findElement(By.id("input-limit")));
		showdropdown.selectByVisibleText("25");
		
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div[3]/div/div/div/div[2]/button")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div[1]/div/ul[2]/li[2]")).click();
		Thread.sleep(3000);
		
		WebElement specTable = driver.findElement(By.id("tab-specification"));
		if (specTable.isDisplayed()) {
            System.out.println("Specification details are present.");
        }
		driver.findElement(By.xpath("//button[@data-original-title='Add to Wish List']")).click();
        Thread.sleep(2000);
        
        WebElement wishMsg = driver.findElement(By.cssSelector(".alert-success"));
        if (wishMsg.getText().contains("Success: You have added Apple Cinema 30\" to your wish list!")) {
            System.out.println("Wish list success message verified.");
        }
        
        
        driver.findElement(By.name("search")).sendKeys("Mobile");
        
        driver.findElement(By.cssSelector(".btn.btn-default.btn-lg")).click();
        
        driver.findElement(By.id("description")).click();
        
        driver.findElement(By.id("button-search")).click();
        
        driver.findElement(By.linkText("HTC Touch HD")).click();
        
        WebElement qtyBox = driver.findElement(By.id("input-quantity"));
        qtyBox.clear();
        qtyBox.sendKeys("3");
        
        driver.findElement(By.id("button-cart")).click();
        Thread.sleep(2000);
        
        WebElement cartMsg = driver.findElement(By.cssSelector(".alert-success"));
        if (cartMsg.getText().contains("Success: You have added HTC Touch HD to your shopping cart!")) {
            System.out.println("Cart success message verified.");
        }
        
        driver.findElement(By.xpath("/html/body/header/div/div/div[3]/div/button")).click();
        Thread.sleep(5000);

        
        WebElement cartTable = driver.findElement(By.cssSelector(".table-responsive"));
        if (cartTable.getText().contains("HTC Touch HD")) {
            System.out.println("HTC Touch HD verified in shopping cart.");
            Thread.sleep(3000);
        }

        
        driver.findElement(By.linkText("Checkout")).click();
        Thread.sleep(2000);

        
        driver.findElement(By.xpath("/html/body/nav/div/div[2]/ul/li[2]/a/span[1]")).click();
        driver.findElement(By.linkText("Logout")).click();

        
        WebElement logoutHeading = driver.findElement(By.xpath("//h1[text()='Account Logout']"));
        if (logoutHeading.isDisplayed()) {
            System.out.println("Logout verified successfully.");
        }

        
        driver.findElement(By.linkText("Continue")).click();

        
        driver.quit();
	}

}
