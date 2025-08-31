import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.seleniumtest.util.WebDriverUtil;

import net.bytebuddy.asm.Advice.AllArguments;

public class javaExcutor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver chromeDriver =WebDriverUtil.getChromeDriver();
		
		chromeDriver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement name =chromeDriver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']"));
		
		JavascriptExecutor js=(JavascriptExecutor)chromeDriver;
		// sendkeys in field box
		js.executeScript("arguments[0].setAttribute('value','Niketan')",name); //Alternative sendkeys method
		
		
		//Alternative click button
		WebElement genderButton =chromeDriver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("Arguments[0].click()",genderButton); //Clicking the button
		
	}

}
