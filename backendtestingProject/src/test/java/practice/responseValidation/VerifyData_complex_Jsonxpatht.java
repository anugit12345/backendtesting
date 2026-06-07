package practice.responseValidation;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class VerifyData_complex_Jsonxpatht {

	@Test
	public void sampletest()
	{
		Response resp = given().get("http://49.249.28.218:8091/projects-paginated");
	resp.then().log().all();
		
		List<String> list = JsonPath.read(resp.asString(),".content[*].projectId");
		for(String data:list) {
			System.out.println(list);
		}
		
		List<String> list1 = JsonPath.read(resp.asString(),".content[*].[?(@.projectName=='dkp_ninza11')].projectId");
		String actprojId=list1.get(0);//to get only one data
		
		Assert.assertEquals(actprojId, "NH_PROJ_064");
		
		//extract firstprojectid//bdvalidation//request chaining
	}
}
