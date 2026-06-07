package graph_QLTesting;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class Addproject_test {
@Test
	public void sampleQuerry()
	{
		String querry="mutation { addProject( projectName: \"NewProject1\", teamSize: 0, createdBy: \"Anusha\","
				+ " createdOn: \"2024-07-05\", status: \"Created\" ) { projectId projectName teamSize createdBy createdOn status } }";
		
		
		given().contentType(ContentType.JSON)
		.body(querry).when()
		.post("http://49.249.28.218:8091/addProject-graphql")
		.then().log().all();
				
	}
}
