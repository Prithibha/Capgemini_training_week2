package authentication_techniques;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateARepoPriority {
	@Test(priority = 0)
	public void createRepo() {
		File json_file = new File("./src/test/resources/createRepo_data.json");

	    Response response = RestAssured.given()
	            .contentType(ContentType.JSON)
	            .body(json_file)

	    .when()
	            .post("https://api.github.com/user/repos");

	    response.then().log().all()
	    .assertThat()
	    .statusCode(201)
	    .statusLine("HTTP/1.1 201 Created");
	    
		
	}
	@Test(priority = 1)
	public void getRepo() {

	    Response response = RestAssured.given()
	            .pathParam("username", "Prithibha")
	            .pathParam("reponame", "Vidhya3")

	    .when()
	            .get("https://api.github.com/repos/{username}/{reponame}");

	    response.then().log().all()
	    .assertThat()
	    .statusCode(200)
	    .statusLine("HTTP/1.1 200 OK");
	}
	@Test(priority = 2)
	public void updateRepo() {

	    File json_file = new File("./src/test/resources/updateARepo_data.json");
	    Response response = RestAssured.given()
	            .pathParam("username", "Prithibha")
	            .pathParam("reponame", "Vidhya3")	            //.header("Authorization", token)
	            .contentType(ContentType.JSON)
	            .body(json_file)

	    .when()
	            .patch("https://api.github.com/repos/{username}/{reponame}");

	    response.then().log().all()
	            .assertThat()
	            .statusCode(200)
	            .statusLine("HTTP/1.1 200 OK");
	}

	@Test(priority = 3)
	public void deleteRepo() {

	    Response response = RestAssured.given()
	            .pathParam("username", "Prithibha")
	            .pathParam("reponame", "Vidhya3")

	    .when()
	            .delete("https://api.github.com/repos/{username}/{reponame}");

	    response.then().log().all()
	            .assertThat()
	            
	            .statusCode(204)
	            .statusLine("HTTP/1.1 204 No Content");
	}
}
