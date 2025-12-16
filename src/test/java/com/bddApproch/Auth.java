package com.bddApproch;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class Auth {
	
	@Test
	private void basicAuth() {
		given()
			.baseUri("https://postman-echo.com/basic-auth")
			.auth()
			.basic("postman","password" )
		.when()
			.get()
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test
	private void bearerToken() {
		given()
			.baseUri("https://api.github.com/user/repos")
			.header("Authorization", "Bearer ghp_AQYhZLk3048EiKfMEzZwlSI5kr4rh33R42U3")
		.when()
			.get()
		.then()
			.statusCode(200)
			.log().all();
		
	}
	
}
