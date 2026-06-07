package graph_QLTesting;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class GetAllproject_Graphql {

	@Test
	public void sampleQuerry()
	{
		String querry="{ getAllProjects{ projectId projectName status } }";
		given().contentType(ContentType.JSON)
		.body(querry).when()
		.post("http://49.249.28.218:8091/getAll")
		.then().log().all();
				
	}
	
	@Test
	public void sampleQuerry1()
	{
		String querry="{ getAllProjects{ projectId  status } }";
		given().contentType(ContentType.JSON)
		.body(querry).when()
		.post("http://49.249.28.218:8091/getAll")
		.then().log().all();
				
	}
}
