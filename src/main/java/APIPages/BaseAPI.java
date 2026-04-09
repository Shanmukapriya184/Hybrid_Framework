package APIPages;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseAPI implements IRetryAnalyzer {
    protected static RequestSpecification requestSpecification ;
    protected static ResponseSpecification responseSpecification;

    private int count = 0;
    private static final int maxRetry = 2;

    @BeforeMethod
    public void setup() {

        requestSpecification = new RequestSpecBuilder()
                    .setBaseUri("https://restful-booker.herokuapp.com")
                    .addHeader("Content-Type","application/json")
                    .addCookie("token", "abc123def456")
                    .build();

            responseSpecification = new ResponseSpecBuilder()
                    .expectContentType("application/json")
                    .expectStatusCode(200)
                    .build();
        }



    @AfterMethod
    @Override
    public boolean retry(ITestResult result) {

        String msg = result.getThrowable().getMessage();

        if (msg.contains("500") || msg.contains("502") || msg.contains("504") || msg.contains("503")) {
            if (count < maxRetry) {
                count++;
                return true;
            }
        }
        return false;
    }
}
