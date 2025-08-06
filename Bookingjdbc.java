package BusResjdbc;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.*;
import java.text.SimpleDateFormat;

public class Bookingjdbc {
    String passengerName;
    static int busNo;
    static Date date;


    void Bookingjdbc() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the PassengerName");
        passengerName = scan.next();
        System.out.println("Enter the BusNo");
        busNo = scan.nextInt();
        System.out.println("Enter the Date in the form of dd-mm-yyyy");
        String dateInput = scan.next();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

        try {
            date = dateFormat.parse(dateInput);
        } catch (ParseException e) {
            System.out.println("invalid date");
        }

    }

    public static boolean isAvailable() throws SQLException {
        BusDAO busdao=new BusDAO();
        BookingDAO bookingdao=new BookingDAO();
        int capacity = busdao.getCapacity(busNo);


        int booked= bookingdao.getBookedCount(busNo,date);

        return booked<capacity;
    }
}
