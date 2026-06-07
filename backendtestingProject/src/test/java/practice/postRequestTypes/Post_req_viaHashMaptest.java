package practice.postRequestTypes;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

public class Post_req_viaHashMaptest {

	@Test
	public void postDataToServer()
	{
		
		HashMap<String, Object> map = new HashMap();//key is always string. value it varry so Object {it supports all datatypes
		
		map.put("createdBy", "AnushaM");
		map.put("projectName", "Newproject6");
		map.put("status", "Created");
		map.put("teamSize", 0); 
		
		given().contentType(ContentType.JSON)
		.body(map).when().post("http://49.249.28.218:8091/addProject")
		.then().assertThat().statusCode(201).log().all();
	
	}
}
