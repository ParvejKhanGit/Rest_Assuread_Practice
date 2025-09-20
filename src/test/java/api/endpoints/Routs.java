package api.endpoints;

public class Routs {
	
	public static String baseurl="https://petstore.swagger.io/v2";
	
	//Store order
	
	public static String poststoreorder= baseurl + "/store/order";
	public static String getstoreorder= baseurl + "/store/order/{orderId}";   
	public static String getstorinventory= baseurl + "/store/inventory"; //https://petstore.swagger.io/v2/store/inventory
	public static String deletestoreorder= baseurl + "/store/order/{orderId}";

}
