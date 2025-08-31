import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.seleniumtest.util.WebDriverUtil;

public class uploadSingleMultipleFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver chromeDriver =WebDriverUtil.getChromeDriver();
		chromeDriver.get("https://davidwalsh.name/demo/multiple-file-upload.php");	
		chromeDriver.manage().window().maximize(); 
		
		//1.single file upload::
		/*
		WebElement chooseFile =chromeDriver.findElement(By.xpath("//input[@id='filesToUpload']"));
		chooseFile.sendKeys("C:\\automation\\automation1.txt");
		
		
		WebElement filename =chromeDriver.findElement(By.xpath("//ul[@id='fileList']//li"));
		
		if(filename.getText().equals("automation1.txt")){
			System.out.println("File upload succesfully");
		}
		else {
			System.out.println("File not upload succesfully");
		}
		*/
	
		//2.Multiple files uploads
		String Mainpath="C:\\automation\\";
		String file1="automation1.txt";
		String file2="automation2.txt";
		
		String firstFile =Mainpath+file1;
		String secondFile =Mainpath+file2;
		String xpath="//input[@id='filesToUpload']";
		
		chromeDriver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(firstFile+ "\n"+secondFile);
		int uploadedFileSize=chromeDriver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		
		List<String> listfilename=new ArrayList<String>();
		List<WebElement> fileElements = chromeDriver.findElements(By.xpath("//ul[@id='fileList']//li")); //list of file element
		
		
		for (WebElement item : fileElements) {
		    String text = item.getText();  // get inner text
		    System.out.println(text);      // print or store it    
		}
		if(file1.equals(fileElements.get(0).getText())) {
			System.out.println(fileElements.get(0).getText() +" File upload succesfully");
	    }
	    if(file2.equals(fileElements.get(1).getText())) {
			System.out.println(fileElements.get(1).getText() +" File upload succesfully");
	    }
		

	
			
		
	
	}

}
