package APITests;

import APIPages.BaseAPI;
import POJO_Classes.Create_Booking.Booking;
import POJO_Classes.Create_Booking.BookingDates;
//import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateBookingClass extends BaseAPI {
    @Test
    public void createBookingMethod(ITestContext context){
        BookingDates dates = new BookingDates();
        dates.setCheckin("2018-01-01");
        System.out.println(dates.getCheckin());
        dates.setCheckout("2019-01-01");
        System.out.println(dates.getCheckout());

        Booking booking = new Booking();
        booking.setFirstname("Priya");
        String firstNameExp = booking.getFirstname();
        booking.setLastname("kammari");
        booking.setTotalprice(2026);
        booking.setDepositpaid(true);
        booking.setAdditionalneeds("BreakFast");
        booking.setBookingdates(dates);

        Response response=
                given()
                .spec(requestSpecification)
                .body(booking)
                .when()
                .post("/booking");

        System.out.println("statusCodeis " + response.getStatusCode());
        response.getStatusCode();
        Assert.assertEquals(response.getStatusCode(), 200);
        //String ActFirstName=response.jsonPath().getString("booking.firstname");
        Assert.assertEquals(response.jsonPath().getString("booking.firstname"),firstNameExp);

        int bookingId= response.jsonPath().getInt("bookingid");
        context.setAttribute("ID",bookingId);

        String frstName= response.jsonPath().getString("booking.firstname");
        context.setAttribute("firstNameCreated",frstName);
    }
}
