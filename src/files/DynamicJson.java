package files;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
public class DynamicJson {
	
//addbook
	@Test(dataProvider = "BooksData")
	public void addBook(String isbn, String aisle) {
		 RestAssured.baseURI="http://216.10.245.166";
		 String response = given().log().all().header("Content-Type","application/json").
				// body(Payload.AddBook("hyuj","59")).
				 //another method
				 body(Payload.AddBook(isbn,aisle)).
		when()
		.post("Library/Addbook.php")
		.then().log().all().assertThat().statusCode(200)
		.extract().response().asString();
		 JsonPath js = ReusableMethods.rawJson(response);
		 String id = js.get("ID");
		 System.out.println(id);
		 
		 }
	//parameterize the API Tests with multiple data sets
	@DataProvider(name="BooksData")
	public Object[][] getData() {
		//array=collection of elements
		//multidimensional array = collection of arrays
		
		return new Object[][] {{"hyui","596"},{"ujik","854"},{"wsd","456"}};
		
	}
	
	   
}
