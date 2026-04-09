package fake_rest_api_authors;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class DeleteAuthor {
    @Test
    public void deleteAuth() {
    	  given()
    	 .pathParam("ID", 7)
    	 
    	 .when()
    	 .delete("https://fakerestapi.azurewebsites.net/api/v1/Authors/{ID}")
    	 
    	 .then()
    	 .log().all()
    	 
    	 .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    }
}
