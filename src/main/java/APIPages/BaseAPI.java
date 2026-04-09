package APIPages;

import io.restassured.RestAssured;

public class BaseAPI {

    public void setup() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
    }
}
