package fake_rest_api_authors;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;
public class GetBookById {
     @Test
     public void getBookID() {
    	 
    	  given()
    	 .pathParam("ID", 3)
    	 
    	 .when()
    	 .get("https://fakerestapi.azurewebsites.net/api/v1/Authors/authors/books/{ID}")
    	 
    	 .then()
    	 .log().all()
    	 
    	 .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
     }
}
