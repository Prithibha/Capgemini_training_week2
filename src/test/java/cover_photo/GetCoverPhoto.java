package cover_photo;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class GetCoverPhoto {
    @Test
    public void getCoverPhoto() {
    	given()
    	
    	
    	.when()
    	.get("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos\r\n"
    			+ "")
    	
    	.then()
   	    .log().all()
   	    .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    }
}
