package basics;

import org.junit.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetmethodTest {
	
	@Test(priority = 1)
	public void Getlist()
	{
		RestAssured.baseURI="https://reqres.in/";
	   RequestSpecification httprequest = RestAssured.given();
	  Response response = httprequest.request(Method.GET, "/api/users/2");
	 
	  System.out.println( response.asPrettyString());
	  
	   int statuscode = response.statusCode();
	   System.out.println("status code for getlist method " +statuscode);
	   org.testng.Assert.assertEquals(statuscode, 200);
	   System.out.println("time for response "+ response.getTime());
	     String id = response.jsonPath().getString("id");
	     // String soldvalue = response.jsonPath().getString("sold");
	     System.out.println("value of id " + id);
	     
	   
	}
	
	@Test(priority = 2)
	public void Createuser()
	{
		
		     RestAssured.baseURI="https://reqres.in/";
		     RequestSpecification httprequest = RestAssured.given();
		     httprequest.contentType("application/json");
		     httprequest.body("{\r\n"
		     		+ "    \"name\": \"morpheus\",\r\n"
		     		+ "    \"job\": \"leader\"\r\n"
		     		+ "}");
		     Response response = httprequest.request(Method.POST ,"/api/users");
		       
		     int statuscode = response.statusCode();
			   System.out.println("status code for Creatuser method " +statuscode);
			   org.testng.Assert.assertEquals(statuscode, 201);
			   System.out.println("time for response for post "+ response.getTime());
			     String id = response.jsonPath().getString("id");
			     // String soldvalue = response.jsonPath().getString("sold");
			     System.out.println("value of created new id " + id);
			     
			   
}
	
	
	
	
	
	
	
	
	
	
	

}
