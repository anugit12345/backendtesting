package graph_QLTesting;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class Shopper {
@Test
public void shoperprofile()
{
	JSONObject jobj=new JSONObject();
	jobj.put("city", "Hassan");
	jobj.put("country", "India");
	jobj.put("email", "anuha@gmail.com");
	jobj.put("firstName", "Anu");
	jobj.put("gender", "FEMALE");
	jobj.put("lastName", "ML");
	jobj.put("password", "anu123");
	jobj.put("phone", "8971431591");
	jobj.put("state", "Karnataka");
	jobj.put("zoneId", "ALPHA");
	//if avilable .config().certificate();SSL and TLS
	given().relaxedHTTPSValidation().contentType(ContentType.JSON)
	.body(jobj).when().post("https://www.shoppersstack.com/shopping/shoppers")
	.then().log().all();
}
}
