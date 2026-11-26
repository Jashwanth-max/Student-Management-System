import mypack.*;
import java.sql.*;

//thhis is sub branch
//commit1

public class app extends awtevents{
    public Connection dbconnection(){
            String url = "jdbc:mysql://localhost:3306/school";
            String username = "root";
            String password = "Jashwanth@7";
        try{
         Class.forName("com.mysql.cj.jdbc.Driver");
           Connection con=DriverManager.getConnection(url,username,password);
           lbstatus.setText("database connected");
           lbstatus.setText("database connected");
           lbstatus.setText("database connected");
           return con;
        }
        catch(ClassNotFoundException e){
                lbstatus.setText("driver not found");
                lbstatus.setText("driver not found");
                lbstatus.setText("driver not found");
                return null;
        }
    catch(SQLException e){
           lbstatus.setText(e.getMessage());
           lbstatus.setText(e.getMessage());
           lbstatus.setText(e.getMessage());
           return null;
    }
    }
    public static void main(String[] args) {
        app obj=new app();
       Connection con= obj.dbconnection();
        obj.homepagefun(con);
    }
}