package fake_rest_api_books;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class UpdateBook {
    @Test
    public void updatBook() {
    	given()
    	.pathParam("ID", 67)
    	.contentType(ContentType.JSON)
    	.body("{\r\n"
    			+ "  \"id\": 67,\r\n"
    			+ "  \"title\": \"Life\",\r\n"
    			+ "  \"description\": \"string\",\r\n"
    			+ "  \"pageCount\": 0,\r\n"
    			+ "  \"excerpt\": \"string\",\r\n"
    			+ "  \"publishDate\": \"2026-03-12T05:07:34.816Z\"\r\n"
    			+ "}")
    	
    	.when()
    	.put("https://fakerestapi.azurewebsites.net/api/v1/Books/{ID}")
    	
    	.then()
   	    .log().all()
   	    .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    }
}
