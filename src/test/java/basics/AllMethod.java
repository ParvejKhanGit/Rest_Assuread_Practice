package basics;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.payload.Store;


import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import org.hamcrest.collection.*;
import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;

public class AllMethod {
	
	
	 Faker faker;
	 Store userpayload;
	 
	 @BeforeClass
	 public void setupdata()
	 {
		  faker=new Faker();
		 
		  userpayload=new Store();
			
		  DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
		  ZonedDateTime shipDate = ZonedDateTime.now(ZoneOffset.UTC).plusDays(faker.number().numberBetween(1, 10));

		  userpayload.setId(faker.number().numberBetween(1, 10));
		  userpayload.setPetId(faker.number().randomNumber());
		  userpayload.setQuantity(faker.number().numberBetween(1, 1000));
		  userpayload.setShipDate(shipDate.format(formatter)); // ✅ convert to string
		  userpayload.setStatus(faker.options().option("placed", "approved", "delivered")); // ✅ use string options
		  userpayload.setComplete(faker.bool().bool()); // ✅ use boolean
		 
	 }
	 
	@Test(priority = 1)
	public void addstore()
	{
	RestAssured.
	given()
	.baseUri("https://petstore.swagger.io/v2")
	.headers("Content-Type", "application/json")
	.body(userpayload)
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
		.get("/store/order/" +userpayload.getId())
		
		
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
		.delete("/order/" +userpayload.getId())
		
		
		
		.then()
		.statusCode(200);
	}
	
	
	

}
