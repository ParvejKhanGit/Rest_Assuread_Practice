package api.test;

import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.payload.Store;
import io.restassured.RestAssured;

public class StoreTest {
	 Faker faker;
	 Store storepayload;
	 
	 @BeforeClass
	 public void setupdata()
	 {
		  faker=new Faker();
		 
		  storepayload=new Store();
			
		  DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
		  ZonedDateTime shipDate = ZonedDateTime.now(ZoneOffset.UTC).plusDays(faker.number().numberBetween(1, 10));

		  storepayload.setId(faker.number().numberBetween(1, 10));
		  storepayload.setPetId(faker.number().randomNumber());
		  storepayload.setQuantity(faker.number().numberBetween(1, 1000));
		  storepayload.setShipDate(shipDate.format(formatter)); // ✅ convert to string
		  storepayload.setStatus(faker.options().option("placed", "approved", "delivered")); // ✅ use string options
		  storepayload.setComplete(faker.bool().bool()); // ✅ use boolean
		 
	 }
	 
	@Test(priority = 1)
	public void addstore()
	{
	RestAssured.
	given()
	.baseUri("https://petstore.swagger.io/v2")
	.headers("Content-Type", "application/json")
	.body(storepayload)
	.log()
	.all()
	
	.when()
	.post("/store/order")
	
	.then()
	.statusCode(200)
	.log()
	.all();
		
	}
	
	@Test(priority = 2)
	public void getstore()
	{
		RestAssured.
		given()
		.baseUri("https://petstore.swagger.io/v2")
		
		.when()
		.get("/store/order/" +storepayload.getId())
		
		.then()
		.statusCode(200)
		.log()
		.all()
		.extract()
		.asPrettyString();
	}
	
	
	@Test(priority = 3)
	public void deletestore()
	{
		RestAssured.
		given()
		.baseUri("https://petstore.swagger.io/v2/store")
	
		.when()
		.delete("/order/" +storepayload.getId())
		
		.then()
		.statusCode(200);
	}
	
	
	


}
