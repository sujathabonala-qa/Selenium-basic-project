package Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Testautomation {

	private static final String Assert = null;

	public static void main(String[] args) {
		ChromeOptions co = new ChromeOptions();        
	     co.addArguments("--remote-allow-origins=*");  //chrome options method, co is the object , add argument is method-used to clickble
		 ChromeDriver driver=new ChromeDriver(co);  
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
		 driver.get("https://practicetestautomation.com/practice-test-login/"); //get is the method to open application
		  
		 System.out.println("Launching website :-");
		  
		 driver.manage().window().maximize();
		 
		 driver.findElement(By.id("username")).sendKeys("student");
		 driver.findElement(By.id("password")).sendKeys("Password123");
		 driver.findElement(By.className("btn")).click();
		 String url=driver.getCurrentUrl();
		 System.out.println(" current url is" +url);
		 WebElement msg=driver.findElement(By.className("post-title"));
		 System.out.println(" sucess msg is:-"  +msg.getText());
		 
		 // 7. Verify Log out button is displayed
	        WebElement logoutButton = driver.findElement(By.xpath("//a[text()='Log out']"));
	       System.out.println("logout" +logoutButton.isDisplayed());
		 
		 

	}

}
