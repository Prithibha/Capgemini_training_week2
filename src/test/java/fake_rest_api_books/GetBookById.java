package fake_rest_api_books;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;


public class GetBookById {
    @Test
    public void getBookbyId() {
    	given()
    	.pathParam("ID", 67)
    	
    	.when()
    	.get("https://fakerestapi.azurewebsites.net/api/v1/Books/{ID}")
    	
    	.then()
   	    .log().all()
   	    .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    }
}
