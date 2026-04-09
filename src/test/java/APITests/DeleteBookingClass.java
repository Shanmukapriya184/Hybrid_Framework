package APITests;

import APIPages.BaseAPI;
import org.testng.ITest;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteBookingClass extends BaseAPI {
    @Test
    public void testDeleteBookingMethod(ITestContext context){
        int bookingID= (int) context.getAttribute("ID");
        given()
                .spec(requestSpecification)
                .pathParam("bookingId", bookingID)
                .when()
                .delete("/booking/{bookingId}")
                .then()
                .statusCode(204);

    }
}
