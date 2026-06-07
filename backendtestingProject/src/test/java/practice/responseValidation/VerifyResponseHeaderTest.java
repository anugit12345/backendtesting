package practice.responseValidation;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class VerifyResponseHeaderTest {
@Test
public void VerifyHeader()
{
	Response resp = given().get("http://49.249.28.218:8091/projects");
	resp.then().log().all();
	resp.then().assertThat().statusCode(200);
	resp.then().assertThat().statusLine("HTTP/1.1 200 ");
	resp.then().assertThat().header("Connection", "keep-alive");
}
}
