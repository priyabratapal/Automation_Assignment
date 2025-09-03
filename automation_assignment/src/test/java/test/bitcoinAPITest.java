package test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class bitcoinAPITest {
	String baseUrl = "https://api.coingecko.com/api/v3/coins/bitcoin";

    @Test
    public void testBitcoinAPI() {
        Response response = given()
                .when()
                .get(baseUrl)
                .then()
                .statusCode(200) // Ensure API returns 200
                .extract().response();

        
        response.then().body("market_data.current_price.usd", notNullValue());
        response.then().body("market_data.current_price.gbp", notNullValue());
        response.then().body("market_data.current_price.eur", notNullValue());

        
        response.then().body("market_data.market_cap.usd", notNullValue());
        response.then().body("market_data.total_volume.usd", notNullValue());

        
        response.then().body("market_data.price_change_percentage_24h", notNullValue());

        
        String homepageUrl = response.jsonPath().getString("links.homepage[0]");
        Assert.assertNotNull(homepageUrl, "Homepage URL should not be null");
        Assert.assertFalse(homepageUrl.isEmpty(), "Homepage URL should not be empty");

        System.out.println("Homepage URL: " + homepageUrl);
        System.out.println("All validations successfully Passed");
    }

}
