import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.seleniumtest.util.WebDriverUtil;

public class alertHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		alert();
	}
	public static void alert() throws InterruptedException {
		new WebDriverUtil();
		WebDriver chromedriver =WebDriverUtil.getChromeDriver();
		//chromedriver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		//1. Accept popup window
		/*
		chromedriver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Alert alert = chromedriver.switchTo().alert();
		System.out.println("Alert text ::" +alert.getText());
		alert.accept();
		*/
		
		//2.Confirmation alert :: Okay and Cancel button
		/*
		chromedriver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Thread.sleep(5000);
		Alert alert = chromedriver.switchTo().alert();
		System.out.println("Alert text ::" +alert.getText());
		alert.dismiss();
		*/
		
		//3.prompt alert::
		/*
		chromedriver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Thread.sleep(5000);
		Alert alert = chromedriver.switchTo().alert();
		alert.sendKeys("Welcome to Popup");
		alert.accept();
		*/
		
		//***************
		//4 :: IMP : without switchTo() 
		/*
		WebDriverWait mywait =new WebDriverWait(chromedriver, Duration.ofSeconds(10));
		chromedriver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();

		Alert alert = mywait.until(ExpectedConditions.alertIsPresent()); //capture alert window;
		System.out.println("Alert text ::" +alert.getText());
		*/
		
		//5.Authicator Popup ::special pop
		chromedriver.get("https://the-internet.herokuapp.com/basic_auth");
		Thread.sleep(5000);
		Alert alert = chromedriver.switchTo().alert();
		alert.sendKeys("admin");
		
		
		//1.using Username and password to skip popups (Injected URL)
		//chromedriver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");

		
		 
		
	}
	
}
