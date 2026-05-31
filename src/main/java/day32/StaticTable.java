package day32;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
//		1) find total number of rows in a table
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();  //In Multi table in webpage we will using a xpath
//		int rows=driver.findElement(By.tagName("tr")).size();   //In Webpage it's have only on table then you have using a tagname
		System.out.println("No of rows are present into the table :" +rows);
		
//		2) find total number columns in a table
		int cols=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println("No of columns into the table: "+cols);
		
//		3) Read data from specific row and column (ex: 5th row and 1st column)
//		String bookNmae=driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
//		System.out.println("Book of name :"+bookNmae);
		
//		4)Read data from all the rows and columns 
		
		for(int r=2;r<=rows;r++) {
			for(int c=1;c<=cols;c++) {
				String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(value+"\t");
			}
			System.out.println();
		}
		
//		5) Print book names whose author is Mukesh
		for (int r=2;r<=rows;r++) {
			String authorName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			if(authorName.equals("Mukesh")) {
				String bookName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				System.out.println(bookName);
			}
		}
		
//		6) Find total price of all the books
		
		for(int r=2;r<=rows;r++) {
			String price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			System.out.println(price);
		}

	}

}
