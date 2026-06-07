package practice_ser;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Run1_jacksonDeserTest {

	public static void main(String[] args) throws JacksonException, DatabindException, IOException {
ObjectMapper Omap=new ObjectMapper();
project pobJ = Omap.readValue(new File("./Project.json"), project.class);//within the file entire json path will convert into object of pojo class
System.out.println(pobJ.getProjectName());
System.out.println(pobJ.getCreatedBy());
System.out.println(pobJ.getStatus());
System.out.println(pobJ.getTeamsize());
	}

}

