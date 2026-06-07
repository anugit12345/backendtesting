package practice.responseValidation;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.junit.rules.Timeout;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.concurrent.TimeUnit;

public class VerifyResponseTimeTest {
@Test
public void VerifyTime()
{
	Response resp = given().get("http://49.249.28.218:8091/projects");
	resp.then().log().all();
long timetaken = resp.time();
long timetakensec = resp.timeIn(TimeUnit.SECONDS);
System.out.println(timetaken);
System.out.println(timetakensec);

resp.then().assertThat().time(Matchers.lessThan(2000L));

resp.then().assertThat().time(Matchers.greaterThan(300L));

resp.then().assertThat().time(Matchers.both(Matchers.lessThan(2000L)).and(Matchers.greaterThan(300L)));
}
}
