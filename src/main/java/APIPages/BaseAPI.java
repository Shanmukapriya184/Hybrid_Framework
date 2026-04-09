package APIPages;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;

public class BaseAPI {
    protected static RequestSpecification requestSpecification ;
    protected static ResponseSpecification responseSpecification;


    @BeforeClass
    public void setup() {

        requestSpecification = new RequestSpecBuilder()
                    .setBaseUri("https://restful-booker.herokuapp.com")
                    .addHeader("Content-Type","application/json")
                    .build();

            responseSpecification = new ResponseSpecBuilder()
                    .expectContentType("application/json")
                    .expectStatusCode(200)
                    .build();
        }
}
