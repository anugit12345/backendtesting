package pratice;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class SampleTestUsingMtdChainingTest {

	@Test
	public void getRequestTest()
	{
		
		//get("https://reqres.in/api/users?page=2").prettyPrint();//will get only response body
		
		get("https://reqres.in/api/users?page=2").then().log().all();//will get response header and response body as well
		//Response resp = RestAssured.get("https://reqres.in/api/users?page=2");//in restassured supercalss for entaire rtestassured
		//System.out.println(resp.prettyPrint());
		
	}
}
