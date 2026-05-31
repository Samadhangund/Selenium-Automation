package day39;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("Total Number of links: "+links.size());
		
		int noofBrokenlinks=0;
		
		for(WebElement linkelement:links) {
			
			String hrefValue=linkelement.getAttribute("href");
			
			if(hrefValue==null || hrefValue.isEmpty()) {
				System.out.println("href attribute value is null or empty. So not possible to check.");
				continue;
			}
				
//				hit URL to the Server
				try {
					URL linkURL=new URL(hrefValue);  //converted href value from String to URL Format
					HttpURLConnection conn=(HttpURLConnection) linkURL.openConnection(); //open connection to the 
					conn.connect(); //connect to server and sent request the server
					
					if(conn.getResponseCode()>=400) {
						System.out.println(hrefValue+"=====> Broken Link");
						noofBrokenlinks++;
					}
					else {
						System.out.println(hrefValue+"======> Not a Broken Link");
					}
					
				}
			
				catch(Exception e) {
					
				}
			}
			System.out.println("Number of Broken Links: "+noofBrokenlinks);
		}

}
