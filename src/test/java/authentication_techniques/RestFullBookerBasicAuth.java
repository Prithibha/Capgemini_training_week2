package authentication_techniques;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class RestFullBookerBasicAuth {
	@Test
    public void usingbasicAuth() {
   	  given()
   	  .contentType(ContentType.JSON)
   	  .body("{ \"username\": \"admin\", \"password\": \"password123\" }")
   	  
   	  // .pathParam("user", "admin")
   	  //.pathParam("passwd", "password123")
   	  
   	  // .auth().basic("admin","password123")
   	  .log().all()
   	  
   	  .when()
   	  .post("https://restful-booker.herokuapp.com/auth")
   	  
   	  .then()
   	  .log().all();
    }
}
