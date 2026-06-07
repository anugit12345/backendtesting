package typesOf_parameter;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;


public class QueryParameterTest {
@Test
public void sampleTest()
{
	given()
	//.pathParam("projectId", "NH_PROJ_046")
	.queryParam("teamSize", 0)
	.when().get("http://49.249.28.218:8091/project").then().log().all();
}
}
