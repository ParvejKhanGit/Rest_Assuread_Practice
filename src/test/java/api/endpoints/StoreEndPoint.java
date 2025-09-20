package api.endpoints;
import static io.restassured.RestAssured.given;

import api.payload.Store;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class StoreEndPoint {
	
	public static Response poststoreorder(Store Payloads) 
	{
		Response response =given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(Payloads)
				.when()
		        .post(Routs.poststoreorder);
		
		return response;
	}
	public static void getstoreorder() 
	{
		Response response =given()
				.pathParam(null, null)
				.when()
		        .get(Routs.getstoreorder);
		
		
		
	}
	public static int getstorinventory() 
	{
		
		
		return 0;
	}
	public static String deletestoreorder() 
	{
		
		
		return "";
	}

}
