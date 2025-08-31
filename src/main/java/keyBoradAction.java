import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import com.seleniumtest.util.WebDriverUtil;

public class keyBoradAction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver chromedriver =WebDriverUtil.getChromeDriver();
		chromedriver.get("https://text-compare.com/");
		
		chromedriver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("Hello Niketan");
		
		Actions action= new Actions(chromedriver);
		
		//CLT +A  :: selecting all text 
		action.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		
		//CLT +C
		action.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();

		chromedriver.findElement(By.xpath("//textarea[@id='inputText2']")).click();
		action.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();

	}

}
