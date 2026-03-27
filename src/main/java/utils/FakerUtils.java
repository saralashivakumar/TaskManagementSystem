package utils;

import com.github.javafaker.Faker;

public class FakerUtils {

    static Faker faker = new Faker();

    public static String getFirstName() {
        return faker.name().firstName();
    }

    public static String getLastName() {
        return faker.name().lastName();
    }

    public static String getEmail() {
        return faker.internet().emailAddress();
    }

    public static String getPhone() {
        return faker.phoneNumber().subscriberNumber(10);
    }

    public static String getUsername() {
        return faker.name().username();
    }
}