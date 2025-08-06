package BusResjdbc;

import java.util.*;

public class BusDemojdbc {
    public static void main(String[] args) {

        BusDAO busdao=new BusDAO();
      try  {
            busdao.displayBusInfo();

            Scanner scan = new Scanner(System.in);

            int option = 1;
            while (option == 1) {
                System.out.println("Enter 1 to Booking and 2 to exit");
                option = scan.nextInt();
                if (option == 1) {
                    Bookingjdbc bookingjdbc = new Bookingjdbc();
                    bookingjdbc.Bookingjdbc();
                    if (Bookingjdbc.isAvailable()) {

                        BookingDAO bookingdao = new BookingDAO();

                        bookingdao.addBooking(bookingjdbc);

                        System.out.println("Booking confrimed");
                    } else
                        System.out.println("sry seat is full try another bus or try another date");
                }
            }
        }
      catch (Exception e){
          System.out.println(e);
      }
    }
}
