package authentication_techniques;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class BearerToken {
	
		@Test
		public void getId() {
			given()
			.header("Authorization", "Bearer 12345")
			
			.when()
			.get("https://httpbin.org/bearer")
			
			.then()
			.log()
			.all();
		}

	
}
