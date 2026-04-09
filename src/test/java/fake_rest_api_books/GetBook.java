package fake_rest_api_books;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class GetBook {
     @Test
     public void getBook() {
    	 given()
    	 
    	 .when()
    	 .get("https://fakerestapi.azurewebsites.net/api/v1/Books")
    	 
    	 .then()
    	 .log().all()
    	 
    	 .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
     }
}
