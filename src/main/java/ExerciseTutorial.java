import java.time.Duration;
import java.time.temporal.TemporalAmount;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.seleniumtest.util.WebDriverUtil;

public class ExerciseTutorial {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		exercise2Areoplane();
	}

	public static void exercise1() throws InterruptedException {
		WebDriver chromedriver = WebDriverUtil.getChromeDriver();
		chromedriver.get("https://testautomationpractice.blogspot.com/");

		chromedriver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("selenium");
		chromedriver.findElement(By.xpath("//input[@type='submit']")).click();

		WebDriverWait mydriverwait = new WebDriverWait(chromedriver, Duration.ofSeconds(10));
		WebElement wait = (WebElement) mydriverwait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.xpath("//div[@id=\"Wikipedia1_wikipedia-search-results\"]")));

		System.out.println(wait);
		/*
		 * List<WebElement> alllinks =wait.findElements(By.tagName("a")); int count
		 * =alllinks.size(); System.out.println(count);
		 */
	}

	public static void exercise2Areoplane() {
		WebDriver chromedriver = WebDriverUtil.getChromeDriver();
		chromedriver.get("https://blazedemo.com/");
		chromedriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// click on dropdown

	
		chromedriver.findElement(By.xpath("//form[@action='reserve.php']//select[@name='fromPort']")).click();
		// first dropdown select:
		WebElement dropdown1 = chromedriver
				.findElement(By.xpath("//form[@action='reserve.php']//select[@name='fromPort']"));
		Select alldropdown1 = new Select(dropdown1); // special type of select class
		alldropdown1.selectByContainsVisibleText("Boston");

		// second dropdown select:
		chromedriver.findElement(By.xpath("//form[@action='reserve.php']//select[@name='toPort']")).click();
		//
		WebElement dropdown2 = chromedriver
				.findElement(By.xpath("//form[@action='reserve.php']//select[@name='toPort']"));
		Select alldropdown2 = new Select(dropdown2); // special type of select class
		alldropdown2.selectByContainsVisibleText("Rome");

		// click on find flight button
		chromedriver.findElement(By.xpath("//input[@type='submit']")).click();
		
		
		               
       
		
		// count table row and column ::Page 2
		int rows = chromedriver.findElements(By.xpath("//table[@class='table']//tr")).size();
		System.out.println("Row count:: " + rows);
		int columns = chromedriver.findElements(By.xpath("//table[@class='table']//tr")).size();
		System.out.println("Row count:: " + columns);

		// find lowest price
		double lowerprice = 0;
		WebElement chooseThisFligth= null;
		for (int i = 2; i <= rows-1; i++) {
			String price = chromedriver
					.findElement(By.xpath("//table[@class='table']//tr[" + i + "]//td[" + columns + "]")).getText();
			System.out.println(price);
			
			if (!price.isBlank() && lowerprice < Double.valueOf(price.substring(1))) {
				lowerprice=Double.valueOf(price.substring(1));
				 chooseThisFligth= chromedriver.findElement(By.xpath("//input[@type='submit' and @value='Choose This Flight']"));
				

			}

		}chooseThisFligth.click();
	
		//Page3:: fill form and purchase flight ticket
		//fill the form fields.
		chromedriver.findElement(By.xpath("//input[@id='inputName' and @name='inputName']")).sendKeys("Niketan");
		chromedriver.findElement(By.xpath("//input[@id='address' and @name='address']")).sendKeys("1234 mains street");
		chromedriver.findElement(By.xpath("//input[@id='city' and @name='city']")).sendKeys("mumbai");
		chromedriver.findElement(By.xpath("//input[@id='state' and @name='state']")).sendKeys("maharastra");
		chromedriver.findElement(By.xpath("//input[@id='zipCode' and @name='zipCode']")).sendKeys("411023");
		
		//DropDown ::
		chromedriver.findElement(By.xpath("//select[@id='cardType']")).click();
		WebElement dropform= chromedriver.findElement(By.xpath("//select[@id='cardType']"));
		Select drop =new Select(dropform);
		drop.selectByVisibleText("American Express");
		
		//fill the form fields.
		chromedriver.findElement(By.xpath("//input[@id='creditCardNumber' and @name='creditCardNumber']")).sendKeys("1010114413");
		chromedriver.findElement(By.xpath("//input[@id='creditCardMonth' and @name='creditCardMonth']")).sendKeys("12");
		chromedriver.findElement(By.xpath("//input[@id='creditCardYear' and @name='creditCardYear']")).sendKeys("2024");
		chromedriver.findElement(By.xpath("//input[@id='nameOnCard' and @name='nameOnCard']")).sendKeys("Nik Rock");
		
		//Click to Purchase button
		chromedriver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();

		
	}
}
