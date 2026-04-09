package Utils;

import com.github.javafaker.Faker;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class RandomDataGenerator {
    static Faker faker = new Faker();

    public static String getFirstName() {
        return faker.name().firstName();
    }

    public static boolean getDeposit() {
        return faker.bool().bool();
    }

    public static String getLastName() {
        return faker.name().lastName();
    }

    public static int getPrice() {
        return faker.number().numberBetween(100, 1000);
    }


    public static String getCheckinDate() {
        return LocalDate.now()
                .plusDays(10)
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }


    public static String getCheckoutDate() {
        return LocalDate.now()
                .plusDays(11)
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }


}
