package request_chaining;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ApiChainingForNinza {
    public static String project_Id;

     @Test
     public void createProject() {
    	 
    	 File json_file = new File("./src/test/resources/CreateProject_data.json");
    	 Response response = RestAssured.given()
    	    .contentType(ContentType.JSON)
    	    .body(json_file)
    	 
    	 .when()
    	 .post("http://49.249.28.218:8091/addProject");
	       response.then().statusCode(201).log().all();

    	  project_Id = response.jsonPath().getString("projectId");
    	 
    	  System.out.println("the project id is---------->"+project_Id);
    	 
     }
     @Test(dependsOnMethods = "createProject")
     public void getProject() {
    	 Response response = RestAssured.given()
    	            .pathParam("projectId", project_Id)
    	            .when()
    	            .get("http://49.249.28.218:8091/getProject/{projectId}");

    	        response.then().log().all();
     }
     
     @Test(dependsOnMethods = "getProject")
     public void updateProject() {

         File json_file = new File("./src/test/resources/updateProject_data.json");

         Response response = RestAssured.given()
                 .contentType(ContentType.JSON)
                 .pathParam("projectId", project_Id)
                 .body(json_file)

         .when()
                 .put("http://49.249.28.218:8091/project/{projectId}");

         response.then().statusCode(200).log().all();
     }
     @Test(dependsOnMethods = "updateProject")
     public void deleteProject() {

         RestAssured.given()
                 .pathParam("projectId", project_Id)
         .when()
                 .delete("http://49.249.28.218:8091/project/{projectId}")
         .then().statusCode(204)
                 .log().all();
     }
}
