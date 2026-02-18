package RestAssuredConcepts;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetMethod2 {
	@Test
	public void request1() {
		RequestSpecification request = RestAssured.given();
		RestAssured.baseURI = "https://restful-booker.herokuapp.com/";
		RestAssured.basePath = "/booking";
		Response response = request.get();
		System.out.println(response.asString());
	}
	@Test
	public void request2() {
		RequestSpecification request = RestAssured.given();
		RestAssured.baseURI = "https://restful-booker.herokuapp.com/";
		RestAssured.basePath = "/booking";
		Response response = request.get();
		System.out.println(response.asString());
		
	}

}
