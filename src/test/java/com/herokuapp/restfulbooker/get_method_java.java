package com.herokuapp.restfulbooker;
import static io.restassured.RestAssured.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class get_method_java {
	//Using Java Method
	@Test
	public void method() {
		//Get Response
		Response response=RestAssured.get("https://restful-booker.herokuapp.com/booking");
		response.print();
		//Verify response
				Assert.assertEquals(response.getStatusCode(),200 );
		
		//Verify booking ids in response
		List<Integer> booking=response.jsonPath().getList("bookingid");
		Assert.assertFalse(booking.isEmpty(), "List is not Empty");
		
	}

}
