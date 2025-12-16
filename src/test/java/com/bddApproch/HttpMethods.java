package com.bddApproch;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class HttpMethods {
	
	String baseUri = "https://reqres.in/";
	@Test
	public void listusers() {
//		RestAssured.given()
//						.baseUri("https://reqres.in/")
//					.when()
//						.get("api/users?page=2")
//					.then()
//						.statusCode(200)
//						.statusLine("HTTP/1.1 200 OK")
//						.log().all();
		RestAssured.given()
						.baseUri("https://reqres.in/")
					.when()
						.get("api/users?page=2") // 200 OK status code
					.then()
						.statusCode(200);
						
	}
	
	@Test
	public void getSingleUser() {
		RestAssured.given()
						.baseUri("https://reqres.in/")
					.when()
						.get("api/users/2")
					.then()
						.statusCode(200)
						.statusLine("HTTP/1.1 200 OK")
						.log().all();
	}
	
	@Test
	public void singleUserNotFound() {
		RestAssured.given()
						.baseUri("https://reqres.in/")
						.header("x-api-key","reqres-free-v1")
					.when()
						.get("api/users/23")
					.then()
						.statusCode(404)
						.statusLine("HTTP/1.1 404 Not Found")
						.log().all();
	}
	
	@Test
	public void listResources() {
		RestAssured.given()
						.baseUri(baseUri)
					.when()
						.get("api/unknown")
					.then()
						.statusCode(200)
						.statusLine("HTTP/1.1 200 OK")
						.log().all();
	}
	
	@Test
	public void singleResource() {
		RestAssured.given()
						.baseUri(baseUri)
					.when()
						.get("api/unknown/2")
					.then()
						.statusCode(200)
						.statusLine("HTTP/1.1 200 OK")
						.log().all();
	}
	
	@Test
	public void singleResourceNotFound() {
		RestAssured.given()
						.baseUri(baseUri)
						.header("x-api-key","reqres-free-v1")
					.when()
						.get("api/unknown/23")
					.then()
						.statusCode(404)
						.statusLine("HTTP/1.1 404 Not Found")
						.log().all();
	}
	
	@Test
	public void create() {
		RestAssured.given()
						.baseUri(baseUri)
						.header("x-api-key","reqres-free-v1")
						.contentType("application/json")
						.body("{\n"
								+ "    \"name\": \"morpheus\",\n"
								+ "    \"job\": \"leader\"\n"
								+ "}")
					.when()
						.post("api/users")
					.then()
						.statusCode(201)
						.statusLine("HTTP/1.1 201 Created")
						.log().all();
	}
	
	@Test
	public void updatePutMethod() {
		RestAssured.given()
						.baseUri(baseUri)
						.header("x-api-key","reqres-free-v1")
						.contentType("application/json")
						.body("{\n"
								+ "    \"name\": \"morpheus\",\n"
								+ "    \"job\": \"zion resident\"\n"
								+ "}")
					.when()
						.put("api/users/2")
					.then()
						.statusCode(200)
						.statusLine("HTTP/1.1 200 OK")
						.log().all();
	}
	
	@Test
	public void updatePatchMethod() {
		RestAssured.given()
						.baseUri(baseUri)
						.header("x-api-key","reqres-free-v1")
						.contentType("application/json")
						.body("{\n"
								+ "    \"name\": \"morpheus\",\n"
								+ "    \"job\": \"zion resident\"\n"
								+ "}")
					.when()
						.patch("api/users/2")
					.then()
						.statusCode(200)
						.statusLine("HTTP/1.1 200 OK")
						.log().all();
	}
	
	@Test
	public void delete() {
		RestAssured.given()
						.baseUri(baseUri)
						.header("x-api-key","reqres-free-v1")
					.when()
						.delete("api/users/2")
					.then()
						.statusCode(204)
						.statusLine("HTTP/1.1 204 No Content")
						.log().all();

	}
	@Test
	public void registerSuccessfulPost() {
		RestAssured.given()
						.baseUri(baseUri)
						.header("x-api-key","reqres-free-v1")
						.contentType("application/json")
						.body("{\n"
								+ "    \"email\": \"eve.holt@reqres.in\",\n"
								+ "    \"password\": \"pistol\"\n"
								+ "}")
					.when()
						.post("api/register")
					.then()
						.statusCode(200)
						.statusLine("HTTP/1.1 200 OK")
						.log().all();
		
	}
	
	@Test
	public void registerUnsuccessfulPost() {
		RestAssured.given()
						.baseUri(baseUri)
						.header("x-api-key","reqres-free-v1")
						.contentType("application/json")
						.body("{\n"
								+ "    \"email\": \"sydney@fife\"\n"
								+ "}")
					.when()
						.post("api/register")
					.then()
						.statusCode(400)
						.statusLine("HTTP/1.1 400 Bad Request")
						.log().all();
		
	}
	
	@Test
	public void loginSuccessfull() {
		RestAssured.given()
						.baseUri(baseUri)
						.header("x-api-key","reqres-free-v1")
						.contentType("application/json")
						.body("{\n"
								+ "    \"email\": \"eve.holt@reqres.in\",\n"
								+ "    \"password\": \"cityslicka\"\n"
								+ "}")
						.when()
							.post("api/login")
						.then()
							.statusCode(200)
							.statusLine("HTTP/1.1 200 OK")
							.log().all();
		
	}
	@Test
	public void loginUnsuccessfull() {
		RestAssured.given()
						.baseUri(baseUri)
						.header("x-api-key","reqres-free-v1")
						.contentType("application/json")
						.body("{\n"
								+ "    \"email\": \"peter@klaven\"\n"
								+ "}")
						.when()
							.post("api/login")
						.then()
							.statusCode(400)
							.statusLine("HTTP/1.1 400 Bad Request")
							.log().all();
		
	}
	
	@Test
	public void delayedResponse() {
		RestAssured.given()
						.baseUri(baseUri)
						.header("x-api-key", "YOUR_API_KEY")
						.when()
							.get("api/users?delay=3")
						.then()
							.statusCode(200)
							.statusLine("HTTP/1.1 200 OK")
							.log().all();
		
	}
	
	
	
	
	
}
