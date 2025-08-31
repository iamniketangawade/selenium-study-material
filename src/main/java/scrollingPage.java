import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.seleniumtest.util.WebDriverUtil;

public class scrollingPage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver chromeDriver =WebDriverUtil.getChromeDriver();
		chromeDriver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
		
		JavascriptExecutor js=(JavascriptExecutor)chromeDriver;
		
		//1.scroll by down page by pixel number
		//js.executeScript("window.scrollBy(0,7000)");
		//System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//2.Scroll page till page element visible
		WebElement India =chromeDriver.findElement(By.xpath("//img[@alt='Flag of India']"));
		js.executeScript("arguments[0].scrollIntoView();",India);
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//3. scroll down till end of page
		//js.executeScript("window.scrollBy(0,document.body.scrollHeigth)");
		//System.out.println("return window.pageYOffset");
		
		Thread.sleep(5000);
		//4.Go to initial point
		//js.executeScript("window.scrollBy(0,-document.body.scrollHeigth)");
		WebElement topelementpage =chromeDriver.findElement(By.xpath("//h1[normalize-space()='Country flags of the world']"));
		
		js.executeScript("arguments[0].scrollIntoView()",topelementpage);

	
		
	}

}
