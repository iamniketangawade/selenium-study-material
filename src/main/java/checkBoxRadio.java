import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.seleniumtest.util.WebDriverUtil;

public class checkBoxRadio {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		checkbox();
	}
	public static void checkbox() throws InterruptedException {
	
		WebDriver chromedriver = WebDriverUtil.getChromeDriver();
		chromedriver.get("https://testautomationpractice.blogspot.com/");
		
		//select specific checkbox
		chromedriver.findElement(By.xpath("//input[@id=\"sunday\"]")).click();
		
		
		//selecting multiple check box
	   List<WebElement> checkbox =chromedriver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
	   
	   //1::for loop
	   /*
	   for(int i=0;i<checkbox.size();i++) {
		   checkbox.get(i).click();
	   } */
	   
	   //2::
	   /*
	   for(WebElement checkboxs :checkbox) {
		   checkboxs.click();
	   } */
	   //3 :: 
	   /*
	   //conditon :: last 3 checkbox:
	   System.out.println(checkbox.size());
	   
	   int totalNocheckbox =checkbox.size();
	   int howManycheckIselect =3;
	   
	   for(int i=totalNocheckbox-howManycheckIselect; i<checkbox.size();i++) {
		   
		   checkbox.get(i).click();
	   } 
		
		//Contional  first checkbox
	   int totalNocheckbox =checkbox.size();
	   int howManycheckIselect =2;
	   
	   for(int i=0; i<howManycheckIselect;i++) {
		   
		   checkbox.get(i).click();
	   } */
	   
	   int totalNocheckbox =checkbox.size();
	   int howManycheckIselect =3;
	   
	   for(int i=0; i<howManycheckIselect;i++) {
		   
		   checkbox.get(i).click();
	   }
	   
	   Thread.sleep(5000);
	   for(int i=0; i<howManycheckIselect;i++) {
		   if(checkbox.get(i).isSelected());{
			   checkbox.get(i).click();
		   }
	   }
	}

}
