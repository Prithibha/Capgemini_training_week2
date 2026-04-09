package fake_rest_api_activities;

import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GetAllActivity {
    @Test
    public void getAllAct() {
    	 given()
    	
    	.when()
    	.get("https://fakerestapi.azurewebsites.net/api/v1/Activities")
    	
    	.then()
    	
    	.log().all()
    	.assertThat()
		.statusCode(200)
		.statusLine("HTTP/1.1 200 ")
		.time(lessThan(5000L));;
    	
    }
}
