package fake_rest_api_activities;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class DeleteActivity {
    @Test
    public void deleteAct() {
    	 given()
    	 .pathParam("ID", 5)
    	 
    	 .when()
    	 .delete("https://fakerestapi.azurewebsites.net/api/v1/Activities/{ID}")
    	 
    	 .then()
    	 .log().all()
    	 
    	 .assertThat()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK")
			.time(lessThan(5000L));
    }
    
}
