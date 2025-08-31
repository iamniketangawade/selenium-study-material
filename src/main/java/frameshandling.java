import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.seleniumtest.util.WebDriverUtil;

public class frameshandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		frames();
	}
	public static void frames() throws InterruptedException {
		
		WebDriver chromedriver =new WebDriverUtil().getChromeDriver();
		chromedriver.get("https://ui.vision/demo/webtest/frames/");
		chromedriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Frame1 ::
		WebElement frame1 = chromedriver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		chromedriver.switchTo().frame(frame1);
		chromedriver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Frame1");
		
		//Frame2::
		chromedriver.switchTo().defaultContent(); // Default :: we can't direct switch to frame by frame
		
		WebElement frame2 = chromedriver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		chromedriver.switchTo().frame(frame2);
		chromedriver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Frame2");	
		
		//Frame3::
		chromedriver.switchTo().defaultContent();
		WebElement frame3 = chromedriver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		chromedriver.switchTo().frame(frame3);
		chromedriver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("Frame3");	
		
		//interacting inner frame ::part of frame 3
		chromedriver.switchTo().frame(0);  //switching to Frame3:frame1
		chromedriver.findElement(By.xpath("//div[@id='i6']//div[@class='AB7Lab Id5V1']")).click();
		
		
		
		//Frame5
		chromedriver.switchTo().defaultContent(); //webdriver come to main page.
		WebElement frame5 =chromedriver.findElement(By.xpath("//frame[@src='frame_5.html']"));
		chromedriver.switchTo().frame(frame5);
		chromedriver.findElement(By.xpath("//a[normalize-space()='https://a9t9.com']")).click();
	}

}
