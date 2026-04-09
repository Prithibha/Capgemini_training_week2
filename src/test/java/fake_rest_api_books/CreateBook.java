package fake_rest_api_books;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class CreateBook {
    @Test
    public void createBook() {
    	given()
    	.contentType(ContentType.JSON)
    	.body("{\r\n"
    			+ "  \"id\": 200,\r\n"
    			+ "  \"title\": \"string\",\r\n"
    			+ "  \"description\": \"string\",\r\n"
    			+ "  \"pageCount\": 0,\r\n"
    			+ "  \"excerpt\": \"string\",\r\n"
    			+ "  \"publishDate\": \"2026-03-12T05:02:49.094Z\"\r\n"
    			+ "}")
    	
    	.when()
    	.post("https://fakerestapi.azurewebsites.net/api/v1/Books")
    	
    	.then()
   	    .log().all()
   	 
   	    .assertThat()
	 		.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    }
}
