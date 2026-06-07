package practice.postRequestTypes;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import PojoClass.Utility.ProjectPojo;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.util.Random;

public class Post_req_viaPOJOtest {

	@Test
	public void postDataToServer()
	{
		Random random=new Random();
		int rannum = random.nextInt(5000);
		ProjectPojo pojo=new ProjectPojo("Anusha", "SCM_"+rannum, "Created", 0);
		
		given().contentType(ContentType.JSON)
		.body(pojo).when().post("http://49.249.28.218:8091/addProject")
		.then().assertThat().statusCode(201).log().all();
	
	}
}
