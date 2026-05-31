package day37;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		
		/*
		driver.get("https://the-internet.herokuapp.com/upload");
		driver.manage().window().maximize();
		
//		Single file Upload --->Test1.txt
		driver.findElement(By.xpath("//input[@id='file-upload']")).sendKeys("C:\\Samadhan\\Test1.txt");
		
		driver.findElement(By.xpath("//input[@id='file-submit']")).click();
		
		if(driver.findElement(By.xpath("//div[@id='uploaded-files']")).getText().equals("Test1.txt")) {
			System.out.println("File is Uploaded Sucessfully");
		}
		else {
			System.out.println("Upload Failed");
		}
		
		*/
		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		/*
		
//		Single file Upload --->Test1.txt
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Samadhan\\Test1.txt");
				
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li']")).getText().equals("Test1.txt")) {
			System.out.println("File is Uploaded Sucessfully");
		}
		else {
			System.out.println("Upload Failed");
		}
		
		*/
		
//		Multiple files uploaded
		String file1="C:\\Samadhan\\Test1.txt";
		String file2="C:\\Samadhan\\Test2.txt";
		
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
		
		/*
		int noOfFilesUploaded=driver.findElements(By.xpath("//ul[@id='fileList']//li']")).size();
		
		
//		Validation 1- Number of files
		if(noOfFilesUploaded==2) {
			System.out.println("All Files are Uploaded");
		}
		else {
			System.out.println("Files are not Uploaded or incorrect files Uploaded");
		}
		*/
	
	
//	   Validate file names
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("Test1.txt") &&
				   driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("Test2.txt")) {
			
			System.out.println("Files name Matching");
			
				}
		else {
			System.out.println("Files are not matching");
		}

	}
}
