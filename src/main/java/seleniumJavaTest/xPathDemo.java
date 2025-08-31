package seleniumJavaTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xPathDemo {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		amazon();
	}
	public static void amazon() {
		WebDriver mydriver =new ChromeDriver();
		mydriver.get("https://www.amazon.in/?&tag=v googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=14881691621682437278&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9304056&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		
		//xpath single attributes
		//mydriver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Doll");
	
		//Multiple attribute
		//mydriver.findElement(By.xpath("//input[@id='twotabsearchtextbox'][@name=\"field-keywords\"]")).sendKeys("ball");
	
		//xpath with text
		//mydriver.findElement(By.xpath("//*[text()='Amazon Pay']")).click();
		
		//How to get text of xpath value
		//String element =mydriver.findElement(By.xpath("//*[text()='Amazon Pay']")).getText();
		//System.out.println(element);
		
		//Contains()
		//mydriver.findElement(By.xpath("//input[contains(@id,'twotabsearchtextbox')]")).sendKeys("ball");

		//Start-with
		mydriver.findElement(By.xpath("//input[start-with(@id,two)]")).sendKeys("Pen");
	}
}
