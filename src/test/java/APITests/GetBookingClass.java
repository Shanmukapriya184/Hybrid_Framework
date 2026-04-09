package APITests;

import APIPages.BaseAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

public class GetBookingClass extends BaseAPI {
    @Test(priority =1)
    public void getBookings(){
        Response response =
                given()
                        .spec(requestSpecification)
                        .when()
                        .get("/booking");
        List<Integer> bookingIds=response.jsonPath().getList("bookingid");
        Assert.assertFalse(bookingIds.isEmpty());
        for(int id:bookingIds){
            Assert.assertTrue(id>0);
            Assert.assertNotNull(id);
        }

    }
    @Test
    public Response getBookingMethod(ITestContext context){
        int bookingId= (int) context.getAttribute("ID");
        String firstNameCreated= context.getAttribute("firstNameCreated").toString();
        //int bookingID = 1;
        String firstNameExp="Dilan";
        Response response =
                given()
                        .spec(requestSpecification)
                        .pathParam("bookingId", bookingId)
                        .when()
                        .get("/booking/{bookingId}");
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("firstname"),firstNameCreated);
        return response;
    }

}
