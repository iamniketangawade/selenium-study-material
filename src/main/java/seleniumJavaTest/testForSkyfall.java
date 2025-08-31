package seleniumJavaTest;

import java.net.http.WebSocket;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class testForSkyfall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver mydriver = new ChromeDriver();
		mydriver.get("https://practice.expandtesting.com/");
		mydriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		mydriver.findElement(By.xpath("//a[normalize-space()='Web inputs']")).click();
		
	}

}
