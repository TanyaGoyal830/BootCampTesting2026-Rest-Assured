package RestAssuredConcepts;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetResponseDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.baseURI = "https://restful-booker.herokuapp.com/booking";
		Response response = RestAssured.given().when().get();
		int statusCode = response.getStatusCode();
		System.out.println("statusCode :" + statusCode);
		System.out.println("complete response:");
		System.out.println(response.asString());
		System.out.println("Response Body:");
		System.out.println(response.getBody().asString());
		String statusLine = response.getStatusLine();
		System.out.println("status Line :" + statusLine);
		String contentType = response.getContentType();
		System.out.println("content Type :" + contentType);
		long responseTime = response.getTime();
		System.out.println("Response Type :" + responseTime + "ms");

	}

}
