package RestAssuredConcepts;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorixationDemo {
	@SuppressWarnings("unchecked")
	@Test
	public void BearerToken()
	{	
		RequestSpecification requestSpec = RestAssured.given();	
		requestSpec.baseUri("https://gorest.co.in");
		requestSpec.basePath("/public/v2/users");		
		JSONObject payload = new JSONObject();
		payload.put("name", "Tanya");
		payload.put("gender", "Female");
		payload.put("email", "tanyagoyal830@gmail.com");
		payload.put("status", "Active");		
		String AuthToken = "Bearer bd77d3da56a46435faf30881c040c6adb63bbf200ad6dfd5630a904e404d8d89";	
		requestSpec.headers("Authorization", AuthToken).
		contentType(ContentType.JSON).
		body(payload.toJSONString());		
		Response response = requestSpec.post();//perform post request	
		Assert.assertEquals(response.statusCode()/*actual*/, 201/*expected*/,"check for status code");	
		System.out.println("Responsne status line:" + response.statusLine());
		System.out.println("Response body:" + response.body().asString());		
	}
	@Test
	public void GetWeatherDataByCity()
	{
		//create request specification
		RequestSpecification requestSpec = RestAssured.given();
		requestSpec.baseUri("https://api.openweathermap.org");
		requestSpec.basePath("/geo/1.0/direct?q={city name},&appid={API key}");
		requestSpec.queryParam("city name", "Delhi").queryParam("appid", "8b5c1a180f2a28c158b7959d7d5745b6");
		Response response = requestSpec.get();
		System.out.println("Responsne status line:" + response.statusLine());
		System.out.println("Response body:" + response.body().asString());	
	}

}
