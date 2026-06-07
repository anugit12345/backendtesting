package datadrive_testing;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.IOException;

public class AddmultipleprojectsTest {
@Test(dataProvider = "getData")
public void sampleTest(String pName, String status )
{
	
	String reqbody="{\r\n"
			+ "  \"createdBy\": \"Anusha\",\r\n"
			+ "  \"projectName\": \""+pName+"\",\r\n"
			+ "  \"status\": \""+status+"\",\r\n"
			+ "  \"teamSize\": 0\r\n"
			+ "}";
	given().contentType(ContentType.JSON).body(reqbody).log().all()
	.when().post("http://49.249.28.218:8091/addprojects").then().log().all();
}

@DataProvider
public Object[][] getData() throws EncryptedDocumentException, IOException
{
	ExcelUtility elib=new ExcelUtility();
	int count = elib.getRowCount("Sheet1");
	Object[][]objarr=new Object[count][2];
	
	for(int i=0; i<count; i++)
	{
		objarr[i][0]=elib.getDataFromExcel("Sheet1", i+1, 0);
		objarr[i][1]=elib.getDataFromExcel("Sheet1", i+1, 1);
	}
	
	return objarr;
}
}
