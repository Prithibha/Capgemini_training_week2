package cover_photo;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class UpdateCoverPhoto {
     @Test
     public void updateCoverPhoto() {
    	 given()
    	.contentType(ContentType.JSON)
     	.body("{\r\n"
     			+ "  \"id\": 0,\r\n"
     			+ "  \"idBook\": 98374,\r\n"
     			+ "  \"url\": \"string\"\r\n"
     			+ "}")
     	.pathParam("ID", 77)
     	
     	.when()
     	.put("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{ID}")
     	
     	.then()
    	    .log().all()
    	    .assertThat()
 			.statusCode(200)
 			.statusLine("HTTP/1.1 200 OK")
 			.time(lessThan(5000L));
     }
}
