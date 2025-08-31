import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;

import com.seleniumtest.util.WebDriverUtil;

public class tabWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver chromedriver=WebDriverUtil.getChromeDriver();
		chromedriver.get("https://demo.nopcommerce.com/computers");
		
		/*
		//click register link and open new tab
		WebElement RegisterLink =chromedriver.findElement(By.xpath("//a[@class='ico-register']"));
		
		Actions action =new Actions(chromedriver);
		action.keyDown(Keys.CONTROL).click(RegisterLink).keyUp(Keys.CONTROL).perform(); //open new tab
		
		//switching to 
		 List <String> windowId=new ArrayList(chromedriver.getWindowHandles());
		 
		 chromedriver.switchTo().window(windowId.get(1));
		 
		chromedriver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("Niketan");
		
		chromedriver.switchTo().window(windowId.get(0));
			*/
		// new tab
		//chromedriver.switchTo().newWindow(WindowType.TAB); // opening new tab
		chromedriver.switchTo().newWindow(WindowType.WINDOW); 
		chromedriver.get("https://testautomationpractice.blogspot.com/");
			
			}

}
