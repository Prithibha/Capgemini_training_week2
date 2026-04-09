package authentication_techniques;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
public class OAuth2 {
	@Test
	public void getId() {
		given()
		
		.auth().oauth2("irguirb4743")
		
		
		.when()
		.get("https://httpbin.org/bearer")
		
		.then()
		.log().all();
	}
}
