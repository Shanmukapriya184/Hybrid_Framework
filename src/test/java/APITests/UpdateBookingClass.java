package APITests;

import APIPages.BaseAPI;
import POJO_Classes.Create_Booking.Booking;
import POJO_Classes.Create_Booking.BookingDates;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UpdateBookingClass extends BaseAPI {

    @Test
    public void testUpdateBooking(ITestContext context){
        int bookingID= (int) context.getAttribute("ID");
        BookingDates dates = new BookingDates();
        dates.setCheckin("2019-01-01");
        System.out.println(dates.getCheckin());
        dates.setCheckout("2020-01-01");
        System.out.println(dates.getCheckout());

        Booking booking = new Booking();
        booking.setFirstname("Priya1");
        String firstNameExp = booking.getFirstname();
        booking.setLastname("kammari1");
        booking.setTotalprice(2025);
        booking.setDepositpaid(true);
        booking.setAdditionalneeds("BreakFast");
        booking.setBookingdates(dates);

        Response response= given()
                .spec(requestSpecification)
                .pathParam("bookingId", bookingID)
                .when()
                .put("/booking/{bookingId}");
        Assert.assertEquals(response.getStatusCode(),200);
        Assert.assertEquals(response.jsonPath().getString(booking.getFirstname()),firstNameExp);
    }
}
