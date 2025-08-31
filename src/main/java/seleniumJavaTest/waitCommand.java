package seleniumJavaTest;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class waitCommand {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		switchwindow();
	}
	public static void waitC() throws InterruptedException {
		WebDriver mydriver =new ChromeDriver();
		mydriver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=9452759659192938699&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007788&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		//Thread.sleep(3000); //java command 
		
		//implictWait
		mydriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		mydriver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]")).sendKeys("Hello");
	}
	public static void explictwait() {
		WebDriver mydriver =new ChromeDriver();
		mydriver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=9452759659192938699&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007788&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	
		//explict wait
		WebDriverWait mydriverwait =new WebDriverWait(mydriver, Duration.ofSeconds(10));
		mydriver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]")).sendKeys("Hello");
		
		//how to apply explict wait
		WebElement waitt= (WebElement) mydriverwait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//input[@id=\"twotabsearchtextbox\"]")));
		waitt.sendKeys("Hello");
		
	}
	public static void fluentwait() {
		WebDriver mydriver =new ChromeDriver();
		mydriver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=9452759659192938699&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007788&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	
		WebDriver mywait =(WebDriver) new FluentWait<WebDriver>(mydriver)
				.withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(NoSuchElementException.class);

		     }
	
	public static void switchwindow() {
		WebDriver mydriver =new ChromeDriver();
		mydriver.get("https://www.amazon.in/ref=nav_logo");
		mydriver.findElement(By.xpath("//img[@alt=\"HI essentials pc\"]")).click();		
		
	}
		
		
	
	
}
