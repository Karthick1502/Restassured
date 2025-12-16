package com.bddApproch;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONObject;
import org.testng.annotations.Test;

import com.pojoClasses.PojoClass;

public class CrudOperations {
	
	String baseURI = "https://reqres.in/";
	@Test
	public void listOfUser() {
		given()
			.baseUri(baseURI)
		.when()
			.get("api/users?page=2")
		.then()
			.statusCode(200)
			.log().all()
		.assertThat()
			.body("page", equalTo(2))
		.and()
			.body("total", equalTo(12))
		.and()
			.body("data[0].first_name", equalTo("Michael"))
		.and()
			.body("data[2].last_name", equalTo("Funke"))
		.and()
			.body("support.text", equalTo("Tired of writing endless social media content? Let Content Caddy generate it for you."
					+ ""))
		.and()
			.body("_meta.upgrade_url", equalTo("https://app.reqres.in/upgrade"
					+ ""))
		.and()
			.body("data.find{it.id == 8}.last_name", equalTo("Ferguson"));
		
	}
	
	@Test
	public void post() {
		
		Map< Object, Object> map = new TreeMap<>();
		map.put("name", "karthick");
		map.put("role", "QA tester");
		map.put("salary", 1500000);
		map.put("email", "itskarthi4@gmail.com");
		
		
		JSONObject json = new JSONObject();
		json.put("name", "Nalla muthu");
		json.put("role", "Sr. QA");
		json.put("salary", 1800000);
		json.put("email", "nallamuthu@gmail.com");
		
		File jsonFile = new File("Json.json");
		File jsonDataFile = new File("/Users/javagar/eclipse-workspace/RestAssured_Project/src/test/resources/JsonData/JsonFile.json");
		
		PojoClass pojo = new PojoClass();
		pojo.setName("roshini");
		pojo.setRole("QA tester");
		pojo.setSalary(1220000);
		
		
		given()
			.baseUri(baseURI)
			.header("x-api-key","reqres-free-v1")
			.contentType("application/json")
//			.body(map)
//			.body(json.toString())
//			.body(jsonFile)
			.body(jsonDataFile)
//			.body(pojo)
		.when()
			.post("api/users")
		.then()
			.statusCode(201)
			.log().all();
		
		
	}
	
	
	
	
}
