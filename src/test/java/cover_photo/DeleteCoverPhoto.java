package cover_photo;

import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;


public class DeleteCoverPhoto {
     @Test
     public void deleteCoverPhoto() {
    	 given()
    	 .pathParam("ID", 78)
    	 
    	 .when()
    	 .delete("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{ID}")
    	 
    	 .then()
    	 .log().all()
    	 
    	 .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
     }
}
