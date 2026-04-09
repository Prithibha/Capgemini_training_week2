package fake_rest_api_users;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class UpdateUser {
    @Test
    public void updateUser() {
    	given()
    	.pathParam("ID", 3)
    	.contentType(ContentType.JSON)
      	 .body("{\r\n"
      	 		+ "  \"id\": 3,\r\n"
      	 		+ "  \"userName\": \"hello\",\r\n"
      	 		+ "  \"password\": \"string\"\r\n"
      	 		+ "}\r\n"
      	 		)
   	 
   	 .when()
   	 .put("https://fakerestapi.azurewebsites.net/api/v1/Users/{ID}")
   	 
   	 .then()
   	 .log().all()
   	 
   	 .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    }
}
