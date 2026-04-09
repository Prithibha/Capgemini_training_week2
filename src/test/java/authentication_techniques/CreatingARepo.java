package authentication_techniques;
//import static io.restassured.RestAssured.*;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreatingARepo {
	
	@Test
	public void createRepo() {
		File json_file = new File("./src/test/resources/createRepo_data.json");

	    Response response = RestAssured.given()
	            .contentType(ContentType.JSON)
	            .body(json_file)

	    .when()
	            .post("https://api.github.com/user/repos");

	    response.then().log().all()
	    .assertThat()
	    .statusCode(201);
	    
		
	}
	@Test(dependsOnMethods = "createRepo")
	public void getRepo() {

	    Response response = RestAssured.given()
	            .pathParam("username", "Prithibha")
	            .pathParam("reponame", "Vidhya")

	    .when()
	            .get("https://api.github.com/repos/{username}/{reponame}");

	    response.then().log().all()
	    .assertThat()
	    .statusCode(200);
	}
	@Test(dependsOnMethods = "getRepo")
	public void updateRepo() {

	    File json_file = new File("./src/test/resources/updateARepo_data.json");
	    Response response = RestAssured.given()
	            .pathParam("username", "Prithibha")
	            .pathParam("reponame", "Vidhya")
	            .contentType(ContentType.JSON)
	            .body(json_file)

	    .when()
	            .patch("https://api.github.com/repos/{username}/{reponame}");

	    response.then().log().all()
	            .assertThat()
	            .statusCode(200);
	}

	@Test(dependsOnMethods = "updateRepo")
	public void deleteRepo() {

	    Response response = RestAssured.given()
	            .pathParam("username", "Prithibha")
	            .pathParam("reponame", "Vidhya")

	    .when()
	            .delete("https://api.github.com/repos/{username}/{reponame}");

	    response.then().log().all()
	            .assertThat()
	            .statusCode(204);
	}

}
