package seleniumJavaTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class conditionalMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		conditional();
		
	}
	public static void conditional() {
		WebDriver mydriver =new ChromeDriver();
		//mydriver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=9452759659192938699&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007788&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		
		//isDisplayed
		//boolean logo= mydriver.findElement(By.xpath("//a[@id=\"nav-logo-sprites\"]")).isDisplayed();
		//System.out.println("Logo status ::" +logo);
		
		//isEnabled(Use for input boxes, drop-downs, radio button)
		
		//boolean enable= mydriver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]")).isEnabled();
		//System.out.println("Enabled status ::" +enable);
		
		//isSelected():
		/*
		mydriver.get("https://demo.nopcommerce.com/register");
		mydriver.findElement(By.xpath("//input[@id='gender-male']")).click();
		
		boolean radiobuttonMale =mydriver.findElement(By.xpath("//input[@id='gender-male']")).isSelected();
		System.out.println("Male radio button ::" +radiobuttonMale);
		boolean radiobuttonFemale =mydriver.findElement(By.xpath("//input[@id='gender-female']")).isSelected();
		System.out.println("Femsale radio button ::" +radiobuttonFemale);
		*/
		
		mydriver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=9452759659192938699&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007788&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		mydriver.get("https://demo.nopcommerce.com/register");

		
		
		
		
		
	}

}
