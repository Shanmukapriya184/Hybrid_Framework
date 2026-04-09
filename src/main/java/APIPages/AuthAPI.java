package APIPages;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class AuthAPI extends BaseAPI {

    @Test
    public void generateToken(){
       Response response= given()
                .spec(requestSpecification)
                .body("{\n" +
                        "    \"username\" : \"admin\",\n" +
                        "    \"password\" : \"password123\"\n" +
                        "}")
                .when()
                .post("/auth");
       String token=response.jsonPath().getString("token");
        System.out.println(token);

    }


}
