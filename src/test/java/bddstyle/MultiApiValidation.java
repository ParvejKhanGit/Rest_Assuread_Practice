package bddstyle;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class MultiApiValidation {
	
	
	@Test
	public void createuser()
	{
		RestAssured.baseURI="https://petstore.swagger.io/v2"; //https://petstore.swagger.io/v2/user
		String response = given()
		.header("Content-Type", "application/json") 
		.body("{\r\n"
				+ "  \"id\": 1,\r\n"
				+ "  \"username\": \"ELON\",\r\n"
				+ "  \"firstName\": \"MUSK\",\r\n"
				+ "  \"lastName\": \"ADANI\",\r\n"
				+ "  \"email\": \"eLON@gmail.com\",\r\n"
				+ "  \"password\": \"123\",\r\n"
				+ "  \"phone\": \"989\",\r\n"
				+ "  \"userStatus\": 0\r\n"
				+ "}")
		
		.when()
		.post("/user")
		
		.then()
		.log().all()
		.extract()
		.response()
		.asPrettyString();
		
		
		
	
	
	}
}
