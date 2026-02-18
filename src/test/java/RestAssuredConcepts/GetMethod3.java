package RestAssuredConcepts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetMethod3 {
	final String Base_URI = "https://restful-booker.herokuapp.com/";
	final String Base_Path = "/booking";
	@BeforeClass
	public void setup() {
		RestAssured.baseURI = Base_URI;
		RestAssured.basePath = Base_Path;
	}
	@Test
	public void request1() {
		RequestSpecification request = RestAssured.given();
		Response response = request.get();
		System.out.println(response.asString());
	}
	@Test
	public void request2() {
		
	}

}
