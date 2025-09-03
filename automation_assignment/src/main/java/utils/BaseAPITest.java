package utils;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class BaseAPITest {
	@BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://api.coingecko.com/api/v3";
    }

}
