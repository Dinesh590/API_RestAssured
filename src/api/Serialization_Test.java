package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import pojo.AddPlace;

import static io.restassured.RestAssured.*;

import java.lang.reflect.AccessFlag.Location;
import java.util.ArrayList;
import java.util.List;
public class Serialization_Test {

	public static void main(String[] args) {
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		AddPlace p = new AddPlace();
		p.setAccuracy(50);
		p.setAddress("29, side layout, cohen 09");
		p.setLanguage("French-IN");
		p.setPhone_number("(+91) 983 893 3937");
		p.setWebsite("http://google.com");
		p.setName("Dinesh Ch");
		
		List<String> mylist = new ArrayList<String>();
		mylist.add("shoe park");
		mylist.add("shop");
		p.setTypes(mylist);
		
	pojo.Location l = new pojo.Location();
		
		p.setLocation(l);
		l.setLat(-38.383494);
		l.setLng(33.427362);
		
		
		
		
		Response res= given().log().all(). queryParam("key", "qaclick123")
		.body(p)
		.when().post("maps/api/place/add/json").
		then().assertThat().statusCode(200).extract().response();
		
		String responseString= res.asString();
		System.out.println(responseString);

	}

}


// api body 
/*{
	  "location": {
	    "lat": -38.383494,
	    "lng": 33.427362
	  },
	  "accuracy": 50,
	  "name": "Dinesh Ch",
	  "phone_number": "(+91) 983 893 3937",
	  "address": "29, side layout, cohen 09",
	  "types": [
	    "shoe park",
	    "shop"
	  ],
	  "website": "http://google.com",
	  "language": "French-IN"
	}*/


