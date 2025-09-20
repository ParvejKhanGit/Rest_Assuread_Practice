package basics;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class GetsampleMethod {
	
	public static void main(String[] args) {
		
		getlist();
		
	}
		public static void getlist()
		{
		Response response = RestAssured.get("https://petstore.swagger.io/v2/pet/findByStatus?status=available");
		
		int statuscode = response.getStatusCode();
		
		System.out.println(statuscode);
		
		 String body = response.getBody().asPrettyString();
		
		System.out.println(body);
		
	
		
		
		}
		
		
		  
	}
	
	


