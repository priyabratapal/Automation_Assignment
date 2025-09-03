package test;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.*;
import utils.Base;
import org.openqa.selenium.WebDriver;

public class AddToCart {
	
	 private WebDriver driver;

	    @BeforeMethod
	    public void setUp() {
	        driver = Base.getDriver();
	        driver.get("https://www.ebay.com");
	    }

	    @Test
	    public void testAddBookToCart() {
	        HomePage home = new HomePage(driver);
	        home.searchForItem("book");

	        SearchResult results = new SearchResult(driver);
	        results.clickFirstResult();

	        Item itemPage = new Item(driver);
	        itemPage.addToCart();

	        Cart cartPage = new Cart(driver);
	        String itemCount = cartPage.getCartCount();

	        Assert.assertEquals(itemCount, "1", "Cart should contain 1 item.");
	    }

	    @AfterMethod
	    public void tearDown() {
	        Base.quitDriver();
	    }

}
