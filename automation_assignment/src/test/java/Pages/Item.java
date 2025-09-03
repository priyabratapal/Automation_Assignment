package Pages;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Item {
	 private WebDriver driver;
	 private By addToCartBtn = By.xpath("//*[@id = 'atcBtn_btn_1']");

	    public Item(WebDriver driver) {
	        this.driver = driver;
	        new WebDriverWait(driver, Duration.ofSeconds(20));
	    }

	    public void addToCart() {
	        driver.findElement(addToCartBtn).click();
	    }

}
