package day36;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/slider.php?utm_source=chatgpt.com");
		driver.manage().window().maximize();
		
		Actions act=new Actions(driver);
		
//		Max Slider
		WebElement min_slider=driver.findElement(By.xpath("//input[@id='ageInputId']"));
		System.out.println("Default Location of the min slider: "+min_slider.getLocation());
		
		act.dragAndDropBy(min_slider, 111, 204).perform();
		
//		MinSlider doesn't go to the mobile and check screen shot

	}

}
