package com.sample.crud.withoutBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampletestForPartialUpdateTest {

	@Test
	public void patchDataToServer()
	{
		
		JSONObject jsonobj = new JSONObject();
		
		
		jsonobj.put("projectName", "NewNinza");
		 
		
		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jsonobj.toJSONString());
		
		Response resp = req.patch("http://49.249.28.218:8091/project/NH_PROJ_036");
		resp.then().log().all();
		
		resp.then().assertThat().statusCode(200);
	}
}
