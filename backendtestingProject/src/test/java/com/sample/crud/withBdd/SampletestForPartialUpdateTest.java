package com.sample.crud.withBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampletestForPartialUpdateTest {

	@Test
	public void patchDataToServer()
	{
		
		JSONObject jsonobj = new JSONObject();
		
		
		jsonobj.put("projectName", "NewNinzaninz");
		 
		
		given().contentType(ContentType.JSON).body(jsonobj.toJSONString())
		.when().patch("http://49.249.28.218:8091/project/NH_PROJ_047")
		.then().assertThat().statusCode(200).log().all();
	}
}
