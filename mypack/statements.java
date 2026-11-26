package mypack;
import java.awt.TextArea;
import java.awt.TextField;
import java.sql.*;
public class statements{
   public String forselectAll(Connection con){
    try{
    Statement st=con.createStatement();
    ResultSet rs=st.executeQuery("SELECT * FROM school_students");
String data = String.format("%-12s | %-20s | %-10s\n",
                            "rollno", "name", "classno");

data += "-----------------------------------------------\n";

while (rs.next()) {
    data += String.format("%-12s | %-20s | %-10s\n",
            rs.getString("rollno"),
            rs.getString("name"),
            rs.getString("classno"));
}

data += "-----------------------------------------------\n";

    rs.close();
    st.close();
    return data;
}
catch(Exception e){
   return "error";
}
   }

   public void forselectstu(Connection con,TextField tf1,TextField tf2,TextArea ta){
    try{
    PreparedStatement ps=con.prepareStatement(
        "SELECT name FROM school_students WHERE rollno = ? AND classno = ?" );
        
   if(tf1.getText().trim().isEmpty()||tf2.getText().trim().isEmpty()){
      ta.append("please enter all details");
    }
    else{
       ps.setInt(1,Integer.parseInt(tf1.getText().trim()));
       ps.setInt(2,Integer.parseInt(tf2.getText().trim()));
       ResultSet rs=ps.executeQuery();
       while(rs.next()){
       ta.append("Student Name:"+rs.getString("name"));
       }
    }  
    ps.close();
   }
 catch(Exception e){
 ta.append(e.getMessage());
  }
   }
   public void addstu(Connection con,TextField tf1,TextField tf2,TextField tf3,TextField t){
    try{
    PreparedStatement ps=con.prepareStatement(
        "INSERT INTO school_students VALUES(?,?,?)"
    );
    if(tf1.getText().trim().isEmpty()||tf2.getText().trim().isEmpty()||tf3.getText().trim().isEmpty()){
      t.setText("please enter all details");
    }
    else{
       ps.setInt(2, Integer.parseInt(tf2.getText().trim()));
       ps.setString(1, tf1.getText().trim());
       ps.setInt(3, Integer.parseInt(tf3.getText().trim()));
      int rows=ps.executeUpdate();
      if(rows>0){
        t.setText("one student added successfully");
      }
    }  
    ps.close();
   }
catch(Exception e){
      t.setText("Error: " + e.getMessage());
}
   }
   public void fordeletestu(Connection con,TextField tf1,TextField tf2,TextArea ta){
    try{
    PreparedStatement ps=con.prepareStatement(
        "DELETE FROM school_students WHERE rollno =? AND classno = ?" );
        
   if(tf1.getText().trim().isEmpty()||tf2.getText().trim().isEmpty()){
      ta.append("please enter all details");
    }
    else{
       ps.setInt(1,Integer.parseInt(tf1.getText().trim()));
       ps.setInt(2,Integer.parseInt(tf2.getText().trim()));
       int rows=ps.executeUpdate();
       if(rows>0){
         ta.append("deletd student successfully");
       }
    }  
    ps.close();
   }
 catch(Exception e){
 ta.append(e.getMessage());
  }
   }
}
