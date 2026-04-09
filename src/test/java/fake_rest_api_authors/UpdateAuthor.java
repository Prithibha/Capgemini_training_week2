package fake_rest_api_authors;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;

public class UpdateAuthor {
    @Test
    public void updateAuth() {
    	given()
    	
    	.contentType(ContentType.JSON)
    	.body("{\r\n"
    			+ "  \"id\": 0,\r\n"
    			+ "  \"idBook\": 0,\r\n"
    			+ "  \"firstName\": \"string\",\r\n"
    			+ "  \"lastName\": \"string\"\r\n"
    			+ "}")
    	.pathParam("ID", 5)
    	.when()
    	.put("https://fakerestapi.azurewebsites.net/api/v1/Authors/{ID}")
    	
    	.then()
   	    .log().all()
   	 
   	    .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    }
}
