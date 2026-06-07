package practice.responseValidation;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;

	public class VerifyResponseBody_via_JsonPath {
	@Test
	public void SampleTest()
	{
		Response resp = given().get("http://49.249.28.218:8091/projects-paginated");
		resp.then().log().all();
		
		resp.then().assertThat().body("numberOfElements", Matchers.greaterThanOrEqualTo(20));
		resp.then().assertThat().body("pageable.sort.unsorted", Matchers.equalTo(true));
		resp.then().assertThat().body("content[0].projectId", Matchers.equalTo("NH_PROJ_064"));
		
		
		//resp.jsonPath().get("content[*].projectId");//jsonxpath we cant use * intstead need to add dependency jsonpath
		ArrayList<String> lst = resp.jsonPath().get("content.projectId");
		System.out.println(lst);
		
		
		
		
		
		
		
		
		
		
		
	//before if want to take data we should use,if v use this should use testng assertion
//		int data = resp.jsonPath().get("numberOfElements");
//		System.out.println(data);
//		
//		boolean data1 = resp.jsonPath().get("pageable.sort.unsorted");
//		System.out.println(data1);
//		
//		 String data3 = resp.jsonPath().get("content[0].projectId");
//		System.out.println(data3);
}
	
}
