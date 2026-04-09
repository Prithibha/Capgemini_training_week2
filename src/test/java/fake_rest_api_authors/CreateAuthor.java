package fake_rest_api_authors;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
public class CreateAuthor {
    @Test
    public void createAuth() {
    	given()
    	.contentType(ContentType.JSON)
    	.body("{\r\n"
    			+ "  \"id\": 0,\r\n"
    			+ "  \"idBook\": 3,\r\n"
    			+ "  \"firstName\": \"string\",\r\n"
    			+ "  \"lastName\": \"string\"\r\n"
    			+ "}")
    	
    	.when()
    	.post("https://fakerestapi.azurewebsites.net/api/v1/Authors")
    	
    	.then()
   	 .log().all()
   	 
   	 .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    	
    }
}
