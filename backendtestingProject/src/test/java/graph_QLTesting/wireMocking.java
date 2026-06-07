package graph_QLTesting;

import static io.restassured.RestAssured.*;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class wireMocking {
	@Test
	
	public void debitcard() {
		JSONObject jObj = new JSONObject();
		
		jObj.put("debitCardNum", "1234567887654321");
		jObj.put("cvv", "543");
		jObj.put("expDate", "28/30");
		
		given()
			.contentType(ContentType.JSON)
			.body(jObj)
		.when()
			.post("http://localhost:9999/debitCard")
		.then().log().all();		
	}
}
