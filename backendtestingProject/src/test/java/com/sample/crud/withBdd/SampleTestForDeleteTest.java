package com.sample.crud.withBdd;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class SampleTestForDeleteTest {

	
	@Test
	public void DeleteDataFromServer()
	{
		given().when().delete("http://49.249.28.218:8091/project/NH_PROJ_047")		
.then().assertThat().statusCode(204).
log().all();
	}
}
