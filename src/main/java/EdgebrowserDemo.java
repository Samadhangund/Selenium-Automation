import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EdgebrowserDemo {

    public static void main(String[] args) {

        String path = System.getProperty("user.dir")
                + "\\Drivers\\msedgedriver.exe";

        System.setProperty("webdriver.edge.driver", path);

        WebDriver driver = new EdgeDriver();
        driver.get("https://www.google.com");
    }
}
