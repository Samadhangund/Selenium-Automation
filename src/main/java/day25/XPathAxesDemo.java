package day25;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathAxesDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		driver.manage().window().maximize();
		
//		Self - Selects the Current node
		String text=driver.findElement(By.xpath("//a[contains(text(),'Kirloskar Ferrou')]/self::a")).getText(); // there is no text for parent, so it is 
		System.out.println("Self : "+ text); //Kirloskar Ferrou
		
//		Parent - Selects the parent of the current node (always One)
		text=driver.findElement(By.xpath("//a[contains(text(),'Kirloskar Ferrou')]/parent::td")).getText();
		System.out.println("Parent : "+text); //
		
//		Child - Selects all children of the current node (One or many)
		List <WebElement> childs=driver.findElements(By.xpath("//a[contains(text(),'Kirloskar Ferrou')]/ancestor::tr/child::td"));
		System.out.println("Number of Child Elements:"+childs.size());
		
//		Ancestor - Selects all ancestors (parent, grandparent, etc.)
		text=driver.findElement(By.xpath("//a[contains(text(),'Kirloskar Ferrou')]/ancestor::tr")).getText();
		System.out.println("Ancestor : "+text);
		
//		Descendant - Selects all descendants (children, grandchildren, etc.) of the current node
		List <WebElement> descendant=driver.findElements(By.xpath("//a[contains(text(),'Kirloskar Ferrou')]/ancestor::tr/descendant::*"));
		System.out.println("Number of descendant nodes:"+descendant.size());
		
//		Following - Selects everything in the document after the closing tag of the current node
		List <WebElement>followingnodes=driver.findElements(By.xpath("//a[contains(text(),'Kirloskar Ferrou')]/ancestor::tr/following::tr"));
		System.out.println("Number of following nodes:"+followingnodes.size());
		
//		Preceding - Selects all nodes that appear before the current node in the document
		List <WebElement> preceding=driver.findElements(By.xpath("//a[contains(text(),'Kirloskar Ferrou')]/ancestor::tr/preceding::tr"));
		System.out.println("Number of the Preceding Nodes:"+preceding.size());
		
//		Following - Sibling : Selects all siblings after the current node
		List <WebElement> followingsiblings=driver.findElements(By.xpath("//a[contains(text(),'Kirloskar Ferrou')]/ancestor::tr/following-sibling::tr"));
		System.out.println("Number of Following Siblings:"+followingsiblings.size());
		
//		Preceding-sibling - Selects all siblings before the current node
		List <WebElement> precedingsiblings=driver.findElements(By.xpath("//a[contains(text(),'Kirloskar Ferrou')]/ancestor::tr/preceding-sibling::tr"));
		System.out.println("Number of Preceding Siblings:"+precedingsiblings.size());
		
		
		
		
		
		

	}

}
