package com.herokuapp.restfulbooker;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class get_booking_ {
	
	@Test
	public void getlastname() {
		//Get Response
		Response response=RestAssured.get("https://restful-booker.herokuapp.com/booking/6");
		response.print();
		//Verify response
				Assert.assertEquals(response.getStatusCode(),200 );
		
		//Verify Elementsresponse
		String lastName=response.jsonPath().getString("lastname");
		SoftAssert softassert=new SoftAssert();
	    softassert.assertEquals(lastName,"Brown","The Names are correct");
	    
	    softassert.assertAll();
		
	}
}
