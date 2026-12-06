package model;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

/**
 * This class represents Users.
 *
 * The class is implemented as a Record, which is a new feature in Java 16.
 * The Record is a compact class that is used to declare classes that are used
 * mainly for storing data.
 *
 * You don't need to understand the details of the Record class, it's enough
 * that you know that it's a class that has a set of fields and
 * that it has a constructor that takes the values for thos fields as
 * parameters.
 *
 * The attributes can be accessed using the automatically generated "getter"
 * methods such as id() and firstName(). The Record class also has automatically
 * generated toString(), equals() and hashCode() methods.
 *
 * See more at https://dev.java/learn/records/
 */
public record User(
        long id,
        String firstName,
        String lastName,
        String username,
        String registeredAt) {

    /*
     * You do not need to modify this class in the exercise. If you want, you can
     * add your own methods here.
     *
     * If you want to see how this class is used, see the tests in
     * src/test/java/model/UserTest.java.
     */
    public static long createTimeObject(User user) {

        if (user.registeredAt().contains("T")) {
            String dateTime = user.registeredAt();
            int dateIndex = dateTime.indexOf("T");
            String date = dateTime.substring(0, dateIndex);
            String time = dateTime.substring(dateIndex + 1, dateIndex + 8);

            String[] dateParts = date.split("-");
            int year = Integer.parseInt(dateParts[0]);
            int month = Integer.parseInt(dateParts[1]);
            int dayOfMonth = Integer.parseInt(dateParts[2]);

            String[] timeParts = time.split(":");
            int hour = Integer.parseInt(timeParts[0]);
            int minute = Integer.parseInt(timeParts[1]);
            int second = Integer.parseInt(timeParts[2]);

            LocalDateTime dateTimeRegistration = LocalDateTime.of(year, month, dayOfMonth, hour, minute, second);

            long registrationTime = dateTimeRegistration.toEpochSecond(ZoneOffset.of("Z"));

            return registrationTime;
        }
        return Long.parseLong(user.registeredAt());

    }
}
