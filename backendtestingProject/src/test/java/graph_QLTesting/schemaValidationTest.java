package graph_QLTesting;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import PojoClass.Utility.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class schemaValidationTest {
@Test
public void sample()
{
	ProjectPojo pobj=new ProjectPojo("Anu", "Schema9", "Created", 0);
	 Response res = given().contentType(ContentType.JSON)
			 .body(pobj).when().post("http://49.249.28.218:8091/addProject");
			 res.then().log().all();
			 res.then().body(JsonSchemaValidator.matchesJsonSchema(new File("./src/test/resources/jsonschema.json")));
	
}
}
