package api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import pojo.LoginRequest;
import pojo.LoginResponse;
import pojo.OrderDetail;
import pojo.Orders;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

import groovy.lang.Newify;

public class Ecommerce_ApiTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
		.setContentType(ContentType.JSON).build();
		
		//login via api
		
		LoginRequest loginrequest = new LoginRequest();
		loginrequest.setUserEmail("chapaladinesh@gmail.com");
		loginrequest.setUserPassword("Dinesh@567");
		given().spec(req).body(loginrequest);
		
		//post
		RequestSpecification reqLogin =given().log().all(). spec(req).body(loginrequest);
		LoginResponse loginResponse = reqLogin.when().post("/api/ecom/auth/login").then().log().all(). extract().response()
		.as(LoginResponse.class);

		 System.out.println(loginResponse.getToken());
		 String token =loginResponse.getToken();
		 System.out.println(loginResponse.getUserId());
		 String userid = loginResponse.getUserId();
		 
		 //Add Product
		 RequestSpecification addProductBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
		.addHeader("authorization", token).build();	
		 
		 RequestSpecification reqAddProduct = given().log().all().spec(addProductBaseReq).param("productName", "Laptop")
		 .param("productAddedBy", userid).param("productCategory", "fashion")
		 .param("productSubCategory", "Shirts").param("productPrice", "1150")
		 .param("productDescription", "Lenova").param("productFor", "men")
		 .multiPart("productI mage", new File("C:\\Users\\HP\\Downloads\\image\\download_03.jpg"));
	
		 String addProductResponse = reqAddProduct.when().post("api/ecom/product/add-product").
		 then().log().all().extract().response().asString();
		 JsonPath js = new JsonPath(addProductResponse);
		 String productId = js.getString("productId");
		 
		 // create Order
		 RequestSpecification createOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
					.addHeader("authorization", token).setContentType(ContentType.JSON).build();	
		 OrderDetail orderDetail = new OrderDetail();
		 orderDetail.setCountry("India");
		 orderDetail.setPoductOrderdId(productId);
		 
         List<OrderDetail> orderDetailList = new ArrayList<OrderDetail>();
         orderDetailList.add(orderDetail);
         Orders orders = new Orders();
         orders.setOrders(orderDetailList);
		 
		 RequestSpecification createOrderReq = given().log().all().spec(createOrderBaseReq).body(orders);
      String responseAddorder = createOrderReq.when().post("api/ecom/order/create-order").then().log().all().extract().response().asString();
		 System.out.println(responseAddorder);
		 
		 // delete product
		 RequestSpecification deleteProdBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
					.addHeader("authorization", token).setContentType(ContentType.JSON).build(); 
		 RequestSpecification deleteProdReq = given().log().all().spec(deleteProdBaseReq).pathParam("productId", productId);
		  
		 String deleteProductResponse = deleteProdReq.when().delete("api/ecom/product/delete-product/{productId}").then().log().all().extract().response().asString();
		 
		 JsonPath js1 = new JsonPath(deleteProductResponse);
		 Assert.assertEquals("Product Deleted Successfully",js1.get("message"));
}}
