package ProblemStatement;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Statement6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("search")).sendKeys("Mac");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		
		List<WebElement>products=driver.findElements(By.xpath("//div[contains(@class,'product-layout')]"));
		System.out.println("Print the count :"+products.size());
		
		/*
//		This is my logic 
		List<WebElement> ele1=driver.findElements(By.xpath("//body/div[@id='product-search']/div[@class='row']/div[@id='content']//h4//a"));
		for(WebElement text:ele1) {
			String tt=text.getText();
			System.out.println("Print All product names :"+tt);
		}
		*/
		
		  // ✅ Loop each product
        for (WebElement p : products) {

            String name = p.findElement(By.xpath(".//h4/a")).getText();
            String price = p.findElement(By.xpath(".//p[@class='price']")).getText();

            System.out.println(name + "  ----  " + price);
        }

        driver.quit();

	}

}
