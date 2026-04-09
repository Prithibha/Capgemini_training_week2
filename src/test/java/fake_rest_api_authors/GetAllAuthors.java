package fake_rest_api_authors;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class GetAllAuthors {
    @Test
    public void getAllAuth() {
    	 given()
    	
    	.when()
    	.get("https://fakerestapi.azurewebsites.net/api/v1/Authors")
    	
    	.then()
   	    .log().all()
   	    .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    	
    }
}
