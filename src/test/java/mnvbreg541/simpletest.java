package mnvbreg541;
	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class simpletest {

	    
	    public void simpletest() {
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://www.google.com");

	        driver.findElement(By.name("q"))
	              .sendKeys("Selenium WebDriver", Keys.ENTER);

	        assert driver.getTitle().contains("Selenium");

	        driver.quit();
	    }
	}


	
