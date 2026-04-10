package api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.Assert;

import files.Payload;
import files.ReusableMethods;
public class Basics {

	public static void main(String[] args) throws IOException {
		// validate if add place API is working as expected
		//Add place-> Update Place with New Address -> Get Place to validate if New address is present in response
		
		//given - all input details
		//when - submit the API
		//then - validate the response
		
		//post
		
		/*RestAssured.baseURI="https://rahulshettyacademy.com";
		
		String response = given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json")
		.body(Payload.AddPlace()).when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("APP")).
		header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString(); */
		
		//another method using static paylod we can use this file method
		// content of the file to string -> content of file can convert into byte -> byte data to string
		
		//post
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response = given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json")
		.body(new String( Files.readAllBytes(Paths.get("D:\\Add_Api_Maps.txt")))).when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("APP")).
		header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
		
		System.out.println(response);
		JsonPath js = new JsonPath(response);// for parsing Json
		String placeid = js.getString("place_id");
		System.out.println(placeid);
		
		//update place
		
		//put 
		
		String newAddress = "Nidadavolu";
		given().log().all().queryParam("key", "qaclick123").headers("Content-Type","application/json")
		.body("{\r\n"
				+ "\"place_id\":\""+placeid+"\",\r\n"
				+ "\"address\":\""+newAddress+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}").
		when().put("maps/api/place/update/json")
		.then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));
		
		//get place
		String getPlaceResponse = given().log().all().queryParam("key", "qaclick123")
		.queryParam("place_id",placeid)
		.when().get("maps/api/place/get/json")
		.then().assertThat().log().all().statusCode(200).extract().response().asString();
		
		JsonPath js1 = ReusableMethods.rawJson(getPlaceResponse);
		String actualAddress = js1.getString("address");
		System.out.println(actualAddress);
		Assert.assertEquals(actualAddress, newAddress);
	}

}
