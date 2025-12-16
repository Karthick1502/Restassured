package com.bddApproch;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.pojoClasses.PojoClass;

public class Se_De_Se {
	
	
	@Test
	private void serializationAndDeserialization() throws JsonProcessingException {
		
		Map<Object, Object> map = new HashMap<>();
		map.put("name", "karthick");
		map.put("role", "QA tester");
		map.put("salary", 1500000);
		
		
		System.out.println("=================================");
		System.out.println(map);
		
		System.out.println("=============serilaization ====================");
		JsonMapper mapper = new JsonMapper();
		String jsonData = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(map);
		System.out.println(jsonData);
		
		System.out.println("=============de serialization ====================");
		PojoClass pojo = mapper.readValue(jsonData, PojoClass.class);
		System.out.println(pojo.getName());
		System.out.println(pojo.getRole());
		System.out.println(pojo.getSalary());
	}
	
}
