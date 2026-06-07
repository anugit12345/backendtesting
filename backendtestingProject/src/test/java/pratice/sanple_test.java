package pratice;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class sanple_test {

	@Test
	public void SampleTest()
	{
		Response resp = RestAssured.get("https://reqres.in/api/users?page=2");//in restassured supercalss for entaire rtestassured
		System.out.println(resp.prettyPrint());
	}
}
