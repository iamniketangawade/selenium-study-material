import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.seleniumtest.util.WebDriverUtil;

public class mouseActions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver chromeDriver= WebDriverUtil.getChromeDriver();
		//chromeDriver.get("https://demo.opencart.com.gr/");
		//chromeDriver.get("https://testautomationpractice.blogspot.com/");
		
		chromeDriver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		chromeDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//WebElement desktops =chromeDriver.findElement(By.xpath("//a[normalize-space()='Desktops']"));
		//WebElement Mac =chromeDriver.findElement(By.xpath("//a[normalize-space()='Mac (1)']"));
	
		// 1.Hover ::Mouse hover on webelement
		Actions action =new Actions(chromeDriver);
		//action.moveToElement(desktops).moveToElement(Mac).click().build().perform();
		
		
		//2.right click action 
		//WebElement laptops=chromeDriver.findElement(By.xpath("//a[normalize-space()='Laptops & Notebooks']"));
		//action.contextClick(laptops).perform();
		
		//3.double click 
		/*
		WebElement field1=chromeDriver.findElement(By.xpath("//input[@id='field1']"));
		WebElement field2=chromeDriver.findElement(By.xpath("//input[@id='field2']"));
		WebElement button=chromeDriver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		
		field1.clear();
		field1.sendKeys("Hello Niketan");
		action.doubleClick(button).perform();  //double click
		
		//Validation 
		if(field2.getAttribute("value").equals("Hello Niketan")) {
			System.out.println(field2.getAttribute("value"));
			System.out.println("Successfully copied");
		}
		else { 
			System.out.println("Failed to copied");
		}
		*/

		
		
		
		//3. Drag and Drop
		WebElement rome=chromeDriver.findElement(By.xpath("//div[@id='box6']"));
		WebElement italy=chromeDriver.findElement(By.xpath("//div[@id='box106']"));
		
		WebElement washigton=chromeDriver.findElement(By.xpath("//div[@id='box3']"));
		WebElement usa=chromeDriver.findElement(By.xpath("//div[@id='box103']"));
		
		action.dragAndDrop(rome, italy).perform();
		action.dragAndDrop(washigton, usa).perform();
		
		
	
	}
	

}
