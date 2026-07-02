import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;

public class TestDriver {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

        WebDriver driver = null;
        System.setProperty("webdriver.chrome.driver", "./src/chromedriver");
        driver = new ChromeDriver();
        driver.get("https://www.google.com");
        
        WebElement search_box = driver.findElement(By.id("APjFqb"));
        search_box.sendKeys("NPRU");  
        search_box.sendKeys(Keys.ENTER);
        
        //driver.close();

	}

}