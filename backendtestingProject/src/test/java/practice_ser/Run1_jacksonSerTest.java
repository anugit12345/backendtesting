package practice_ser;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;


@JsonPropertyOrder(
		
	value= {  "createdBy",
			"projectName",
			"teamsize",
			"status"
	}

		)
@JsonIgnoreProperties(
		value= {
				"teamsize"
		},allowSetters = true//mandatory
		
		)
class project //poJO class[Plain old java Object]
{
	private String projectName;
	@JsonProperty(value="created By")
	private String createdBy;
	private int teamsize;
	private String status;
	
	private project() {}	//for deserialization
	public project(String projectName, String createdBy, int teamsize, String status) {
		super();
		this.projectName = projectName;
		this.createdBy = createdBy;
		this.teamsize = teamsize;
		this.status = status;
	}
	public String getProjectName() {//to convert back to json
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public int getTeamsize() {
		return teamsize;
	}
	public void setTeamsize(int teamsize) {
		this.teamsize = teamsize;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
		
}

public class Run1_jacksonSerTest {
public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
	project pojo=new project("SCM", "Anu", 0, "Created");
	ObjectMapper omap=new ObjectMapper();
	omap.writeValue(new File("./Project.json"), pojo);
	System.out.println("=END=");
}
}
