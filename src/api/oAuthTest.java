package api;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;
import pojo.Api;
import pojo.GetCourse;
import pojo.WebAutomation;

public class oAuthTest {
	
	public static void main(String[] args) {
		
		
		String[] courseTitles= {"Selenium Webdriver Java","Cypress","Protractor"};
		String response = given()
		.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials")
		.formParam("scope", "trust")
		.when().log().all()
		.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
		
		System.out.println(response);
		
		JsonPath jsonpath = new JsonPath(response);
		String accessToken = jsonpath.getString("access_token");
		
	/*	String response2 = given()
		.queryParam("access_token", accessToken)
		.when().log().all()
		.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asString(); 
		 System.out.println(response2);*/
		
		
		//implementing Pojo classes
		//deserialization
		GetCourse gc = given()
				.queryParam("access_token", accessToken)
				.when().log().all()
				.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);
		
		
		System.out.println(gc.getLinkedIn());
		System.out.println(gc.getInstructor());
		
		System.out.println( gc.getCourses().getApi().get(1).getCourseTitle());
		
		// another way to validate get course title
		
	    List<Api> apiCourses = gc.getCourses().getApi();
	    for(int i=0;i<apiCourses.size();i++) {
	    	if(apiCourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing")) {
	    		
	    		System.out.println( apiCourses.get(i).getPrice());
	    	}
	    	
	    }
	    //get the course names of web automation
	    ArrayList<String> a = new ArrayList<String>();
	    
	    List<WebAutomation> w = gc.getCourses().getWebAutomation();
		for(int j=0;j<w.size();j++) {
			//System.out.println(w.get(j).getCourseTitle());
			a.add(w.get(j).getCourseTitle());
			
		}
		
		List<String> expectedList = Arrays.asList(courseTitles);
		
		Assert.assertTrue(a.equals(expectedList));
	}

	
	
}

//api body
/*{
    "instructor": "RahulShetty",
    "url": "rahulshettycademy.com",
    "services": "projectSupport",
    "expertise": "Automation",
    "courses": {
        "webAutomation": [
            {
                "courseTitle": "Selenium Webdriver Java",
                "price": "50"
            },
            {
                "courseTitle": "Cypress",
                "price": "40"
            },
            {
                "courseTitle": "Protractor",
                "price": "40"
            }
        ],
        "api": [
            {
                "courseTitle": "Rest Assured Automation using Java",
                "price": "50"
            },
            {
                "courseTitle": "SoapUI Webservices testing",
                "price": "40"
            }
        ],
        "mobile": [
            {
                "courseTitle": "Appium-Mobile Automation using Java",
                "price": "50"
            }
        ]
    },
    "linkedIn": "https://www.linkedin.com/in/rahul-shetty-trainer/"
}*/
