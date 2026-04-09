package fake_rest_api_activities;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class CreateActivity {
    @Test
    public void createAct() {
    	given()
    	.contentType(ContentType.JSON)
    	.body("{\r\n"
    			+ "  \"id\": 117,\r\n"
    			+ "  \"title\": \"FakeAPi\",\r\n"
    			+ "  \"dueDate\": \"2026-03-12T02:53:11.472Z\",\r\n"
    			+ "  \"completed\": true\r\n"
    			+ "}")
    	.when()
    	.post("https://fakerestapi.azurewebsites.net/api/v1/Activities")
    	
    	.then()
    	.log().all()
    	.assertThat()
    	
		.statusCode(200)
		.statusLine("HTTP/1.1 200 ")
		.time(lessThan(5000L));;
    	
    }
}
