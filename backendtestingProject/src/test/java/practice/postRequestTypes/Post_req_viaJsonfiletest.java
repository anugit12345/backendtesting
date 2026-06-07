package practice.postRequestTypes;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.File;

public class Post_req_viaJsonfiletest {

	@Test
	public void postDataToServer() {

		File f = new File("./Project2.json");

		given().contentType(ContentType.JSON).body(f)
		.when().post("http://49.249.28.218:8091/addProject")
		.then().assertThat().statusCode(201).log().all();

	}
}
