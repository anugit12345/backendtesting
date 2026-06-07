package aurhTest;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Outh2_0_test {
@Test
public void sampletest()
{
	Response resp = given()
	.formParam("client id", "")
	.formParam("client_secret", "")
	.formParam("grant_type", "")//given by developer
	.when().post("");
	resp.then();
	
	//capture token from the response[keyclock (outh2.0)] provide token
	
	String token=resp.jsonPath().get("access_token");//key from response
	
	given().auth().oauth2(token).log().all()
	.when().get("").then().log().all();
}
}
