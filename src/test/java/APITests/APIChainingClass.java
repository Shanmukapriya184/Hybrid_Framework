package APITests;

import APIPages.BaseAPI;
import org.testng.ITest;
import org.testng.ITestContext;
import org.testng.annotations.Test;

public class APIChainingClass extends BaseAPI {

    CreateBookingClass createBooking = new CreateBookingClass();
    GetBookingClass getBooking = new GetBookingClass();
    UpdateBookingClass updateBooking = new UpdateBookingClass();
    DeleteBookingClass deleteBooking =  new DeleteBookingClass();
    @Test
    public void testApiChaining(ITestContext context){
        createBooking.createBookingMethod(context);
        getBooking.getBookingMethod(context);
        //updateBooking.testUpdateBooking(context);
        //deleteBooking.testDeleteBookingMethod(context);
    }
}
