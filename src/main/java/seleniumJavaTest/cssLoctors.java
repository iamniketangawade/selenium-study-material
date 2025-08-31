package seleniumJavaTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssLoctors {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		amazon();
	
	}
	public static void amazon() {
		WebDriver mydriver =new ChromeDriver();
		mydriver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=14881691621682437278&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9304056&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		
		//Tag#id
		//mydriver.findElement(By.cssSelector("input#twotabsearchtextbox")).sendKeys("shirt");
	
		//Tag.class(NOTWORK)
		//mydriver.findElement(By.cssSelector("input.nav-input nav-progressive-attribute")).sendKeys("Pen");
		
		//TAG[id=value]
		mydriver.findElement(By.cssSelector(".nav-input nav-progressive-attribute[placeholder=\"Search Amazon.in\"]")).sendKeys("hello");
	
	}
	

}
	