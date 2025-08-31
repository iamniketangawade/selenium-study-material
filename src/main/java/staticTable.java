import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.seleniumtest.util.WebDriverUtil;

public class staticTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	staticTable();
	}
	public static void staticTable() {
		WebDriver chromedriver =WebDriverUtil.getChromeDriver();
		chromedriver.get("https://testautomationpractice.blogspot.com/");
		
		//1.find number of rows in table
		int rows =chromedriver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("rows ::" +rows );
		
		//2.find number of columns in table
				int coloumn =chromedriver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
				System.out.println("coloumn ::" +coloumn );

		//3.read specific data in table
				String data= chromedriver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
				System.out.println("Data ::" +data);
		
		//4. read all data in table
				/*
				for(int i=2;i<=rows;i++) {
					
					int colum = 1;
					for(int j=1;j<=coloumn;j++) {
						//How to edit numerical value in xpath in dynamical value
						
						 String value =chromedriver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td["+j+"]")).getText();
							System.out.print(value +"\t"+"|" );
								}
					System.out.println("");
				}
				*/
				
		//5.Based on conditions::
				/*
				for(int i=2;i<=rows;i++) {
					String authors =chromedriver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td[2]")).getText();
					
					if(authors.equals("Mukesh")) {
						String result =chromedriver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td[1]")).getText();
						System.out.println("Autor"+"\t"+"BooKName");
						System.out.println(authors+"\t"+result);

					}
				}
				*/
				
		//6. table price and sum of price.	
				int total =0;
				for(int i=2;i<=rows;i++) {
					String price=chromedriver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td[4]")).getText();
					
					
					total=total + Integer.parseInt(price);
					}					System.out.println("Sum of total price ::" +total);

					
				
				
					
				
	}

}
