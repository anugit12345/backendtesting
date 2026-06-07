package typesOf_parameter;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;


public class PARAMParameterTest {
@Test
public void sampleTest()
{
	given()
	//.pathParam("projectId", "NH_PROJ_046")
	.param("teamSize", 0).log().all()
	.when().post("http://49.249.28.218:8091/project").then().log().all();
}
}
