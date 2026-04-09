package fake_rest_api_activities;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class UpdateActivity {
     @Test
     public void updateAct() {
    	 given()
    	 .pathParam("ID", 3)
    	 .contentType(ContentType.JSON)
    	 .body("{\n" +
                 "  \"id\": 3,\n" +
                 "  \"title\": \"API\",\n" +
                 "  \"dueDate\": \"2026-03-12T03:01:11.384Z\",\n" +
                 "  \"completed\": true\n" +
                 "}")
    	 
    	 .when()
    	 .put("https://fakerestapi.azurewebsites.net/api/v1/Activities/{ID}")
    	 
    	 .then()
    	 .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
     }
}
