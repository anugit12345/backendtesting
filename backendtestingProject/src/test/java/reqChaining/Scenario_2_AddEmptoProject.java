package reqChaining;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import PojoClass.Utility.EmployeePojo;
import PojoClass.Utility.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.Random;

public class Scenario_2_AddEmptoProject {

	@Test
	public void postDataToServer()
	{
		Random random=new Random();
		int rannum = random.nextInt(5000);
	
		//Api1==>add a projectin the server
		ProjectPojo pojo=new ProjectPojo("Anusha", "SCM_"+rannum, "Created", 0);
		
	Response res = given().contentType(ContentType.JSON)
		.body(pojo).when().post("http://49.249.28.218:8091/addProject");
		res.then().assertThat().statusCode(201).log().all();
		
		//capture projectID from the server
	String projectName = res.jsonPath().get("projectName");
	System.out.println(projectName);
	
	
	//Api==>add employee to same project
EmployeePojo empObj = new EmployeePojo("Software Eng", "07/08/2000", "anu@gmail.com", "User_"+rannum, 3,
		"8972314567", projectName, "Tester","User_"+rannum);

given().contentType(ContentType.JSON)
.body(empObj).when().post("http://49.249.28.218:8091/employees");
res.then().assertThat().statusCode(201).log().all();
	}
}
