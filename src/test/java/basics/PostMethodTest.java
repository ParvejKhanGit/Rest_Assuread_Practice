package basics;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostMethodTest {
	
	
	public static void main(String[] args) {
		
		

	given()
	.baseUri("https://petstore.swagger.io/v2")
	.header("Content-Type", "application/json")   
	.body("{\r\n"
			+ "  \"id\": 11,\r\n"
			+ "  \"petId\": 2,\r\n"
			+ "  \"quantity\": 2,\r\n"
			+ "  \"shipDate\": \"2025-02-02T05:00:37.721+0000\",\r\n"
			+ "  \"status\": \"placed\",\r\n"
			+ "  \"complete\": true\r\n"
			+ "}\r\n"
			+ "")
	
	.log().all()
	
	.when()
	.post("/store/order")
	
	
	.then()
	.statusCode(200)
	.body("id", equalTo(11))
	//body("petid", equalTo(2))
	.log()
	.all()
    .extract()
    .asPrettyString();
		
		
	}

}
