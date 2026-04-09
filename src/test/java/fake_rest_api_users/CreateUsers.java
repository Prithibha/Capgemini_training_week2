package fake_rest_api_users;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class CreateUsers {
    @Test
    public void createUsers() {
    	given()
   	 .contentType(ContentType.JSON)
   	 .body("{\r\n"
   	 		+ "  \"id\": 0,\r\n"
   	 		+ "  \"userName\": \"string\",\r\n"
   	 		+ "  \"password\": \"string\"\r\n"
   	 		+ "}\r\n"
   	 		)
   	 .when()
   	 .post("https://fakerestapi.azurewebsites.net/api/v1/Users\r\n"
   	 		+ "")
   	 
   	 .then()
   	 .log().all()
   	 
   	 .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    }
}
