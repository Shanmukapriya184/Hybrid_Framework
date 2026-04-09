package APITests;

import APIPages.BaseAPI;
import POJO_Classes.Create_Booking.Booking;
import POJO_Classes.Create_Booking.BookingDates;
//import io.restassured.RestAssured;
import Utils.RandomDataGenerator;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import java.awt.*;

import static io.restassured.RestAssured.given;

public class CreateBookingClass extends BaseAPI {
    @Test
    public void createBookingMethod(ITestContext context){
        BookingDates dates = new BookingDates();

        dates.setCheckin(RandomDataGenerator.getCheckinDate());
        dates.setCheckout(RandomDataGenerator.getCheckoutDate());


        Booking booking = new Booking();
        booking.setFirstname(RandomDataGenerator.getFirstName());
        booking.setLastname(RandomDataGenerator.getLastName());
        booking.setTotalprice(RandomDataGenerator.getPrice());
        booking.setDepositpaid(RandomDataGenerator.getDeposit());
        booking.setBookingdates(dates);
        booking.setAdditionalneeds("Breakfast");

        String firstNameExp=booking.getFirstname();

        Response response=
                given().log().all()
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
