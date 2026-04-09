package authentication_techniques;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class GitBearerToken {
	@Test
	public void getId() {
		given()
		
		.when()
		.get("https://api.github.com")
		
		.then()
		.log()
		.all();
	}
}
