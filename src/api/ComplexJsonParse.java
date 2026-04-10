package api;

import files.Payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

	public static void main(String[] args) {
		
		JsonPath js= new JsonPath(Payload.CoursePrice());
		//print no of course returned by api
		
		int count = js.getInt("courses.size()");
		System.out.println(count);
		//print purchase amount
		int totalAmount = js.getInt("dashboard.purchaseAmount");
		System.out.println(totalAmount);
		//print title of the first course
		
		String titlefirstcourse = js.get("courses[2].title");
		System.out.println(titlefirstcourse);
		//print all course titles and their respective prices
		for(int i=0;i<count;i++) {
		String courseTitle =	js.get("courses["+i+"].title");
		System.out.println(js.get("courses["+i+"].price").toString());
		System.out.println(courseTitle);
		}
		//print no of copies sold by RPA course
		System.out.println("print no of copies sold by RPA course");
		for(int i=0;i<count;i++) 
		{
			String courseTitle =js.get("courses["+i+"].title");
			if(courseTitle.equalsIgnoreCase("RPA")) 
			{
				int copies = js.get("courses["+i+"].copies");
				System.out.println(copies);
				break;
			}
		}
		
		
	}
}
