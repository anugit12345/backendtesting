package graph_QLTesting;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class GetprojectByProjectId {

	@Test
	public void sampleQuerry()
	{
		String querry="{ findProject(projectId:\"NH_PROJ_***\"){ projectId projectName status createdBy teamSize } }";
		
		
		given().contentType(ContentType.JSON)
		.body(querry).when()
		.post("http://49.249.28.218:8091/getProjectByProjectId")
		.then().log().all();
				
	}
	
	@Test
	public void Updateproject()
	{
		String querry="mutation { updateProject( projectId: \"NH_PROJ_***\" projectName: \"newOneproject\", teamSize: 1, createdBy: \"John Doe\", createdOn: \"2024-07-05\", status: \"Created\" )"
				+ " { projectId projectName teamSize createdBy createdOn status } }";
		
		
		given().contentType(ContentType.JSON)
		.body(querry).when()
		.post("http://49.249.28.218:8091/getProjectByProjectId")
		.then().log().all();
				
	}
	
}
