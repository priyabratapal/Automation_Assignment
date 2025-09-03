package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.WebElement;


public class SearchResult {
	  private WebDriver driver;
	    private By firstResult = By.xpath("(//li[contains(@class,'s-card s-card--horizontal')]//a[@class='su-link'])[1]");
		private WebDriverWait wait;

	    public SearchResult(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    public void clickFirstResult() {
	        driver.findElement(firstResult).click();
	        String parentWindow = driver.getWindowHandle();

	        WebElement firstBook = wait.until(ExpectedConditions.elementToBeClickable(firstResult));
	        firstBook.click();

	        wait.until(driver -> driver.getWindowHandles().size() > 1);


	        Set<String> windowHandles = driver.getWindowHandles();
	        for (String handle : windowHandles) {
	            if (!handle.equals(parentWindow)) {
	                driver.switchTo().window(handle);
	                break;
	            }
	        }
	    }
	    
}
