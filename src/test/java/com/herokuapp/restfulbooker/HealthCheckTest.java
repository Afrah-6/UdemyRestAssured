package com.herokuapp.restfulbooker;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class HealthCheckTest {
	@Test
	//Using BDD Syntax
	public void tests() {
		given().when().
		get("https://restful-booker.herokuapp.com/ping")
		.then().assertThat().statusCode(201);
	}

}
