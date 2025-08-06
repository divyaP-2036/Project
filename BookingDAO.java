

package BusResjdbc;

import java.util.Date;
import java.sql.*;

public class BookingDAO {

    public int getBookedCount(int busNo,Date date) throws SQLException{
        String query ="select count(passengerName) from booking where busNo=? and travelDate=?";

        Connection con=DbConnection.getConnection();
        PreparedStatement pst= con.prepareStatement(query);
        java.sql.Date sqldate = new java.sql.Date(date.getTime());
        pst.setInt(1,busNo);
        pst.setDate(2,sqldate);
        ResultSet rst= pst.executeQuery();
        if(rst.next()){
            return rst.getInt(1);
        }else
            return 0;

    }  

    public void addBooking(Bookingjdbc bookingjdbc) throws SQLException {
        String query ="insert into booking values(?,?,?)";
        Connection con=DbConnection.getConnection();
        java.sql.Date sqldate = new java.sql.Date(bookingjdbc.date.getTime());
        PreparedStatement pst= con.prepareStatement(query);
        pst.setString(1,bookingjdbc.passengerName);
        pst.setInt(2,bookingjdbc.busNo);
        pst.setDate(3,sqldate);

        pst.executeUpdate();
    }

}
