package fake_rest_api_users;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class DeleteUsers {
    @Test
    public void deleteUser() {
     given()
   	 .pathParam("ID", 5)
   	 
   	 .when()
   	 .delete("https://fakerestapi.azurewebsites.net/api/v1/Users/{ID}")
   	 
   	 .then()
   	 .log().all()
   	 
   	 .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    }
}
