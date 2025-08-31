import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.seleniumtest.util.WebDriverUtil;

public class sliderDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver chromedDriver = WebDriverUtil.getChromeDriver();
		chromedDriver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement slidermin=chromedDriver.findElement(By.xpath("//div[@id='HTML7']//span[1]"));
		System.out.println("Beftore ::"+ slidermin.getLocation()); //(734,2019)
		
		WebElement slidermax=chromedDriver.findElement(By.xpath("//div[@id='HTML7']//span[2]"));
		System.out.println("Beftore max ::"+ slidermax.getLocation()); //(864,2019)

		
		Actions action =new Actions(chromedDriver);
		action.dragAndDropBy(slidermax, -100 , 2019).perform();
		
		//System.out.println("After ::"+ slidermin.getLocation());
		 
		
		
	}

}
