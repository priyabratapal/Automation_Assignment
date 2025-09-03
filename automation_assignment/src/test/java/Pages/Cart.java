package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Cart {
	 	public WebDriver driver;
	    private WebDriverWait wait;

	    private By cartCount = By.xpath("//span[contains(@class,'gh-cart__icon')]");
	    private By cartPopupCount = By.xpath("//div[contains(@class,'atc-layer')]//*[contains(text(),'added to cart') or contains(text(),'items in your cart')]");

	    public Cart(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    public String getCartCount() {
	    	try {
	            WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(cartPopupCount));
	            String count = popup.getText().trim();
	            if (!count.isEmpty()) return count;
	        } catch (Exception e) {
	        }

	        WebElement headerCount = wait.until(ExpectedConditions.visibilityOfElementLocated(cartCount));
	        return headerCount.getText().trim();
	    }
	    
}
