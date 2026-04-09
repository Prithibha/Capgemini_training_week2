package cover_photo;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class CreateCoverPhoto {
    @Test
    public void createCoverPhoto() {
    	given()
    	.contentType(ContentType.JSON)
    	.body("{\r\n"
    			+ "  \"id\": 100,\r\n"
    			+ "  \"idBook\": 0,\r\n"
    			+ "  \"url\": \"string\"\r\n"
    			+ "}")
    	.when()
    	.post("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos\r\n"
    			+ "")
    	
    	.then()
   	    .log().all()
   	    .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    }
}
