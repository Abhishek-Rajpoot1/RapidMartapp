

  package DB;
  import java.sql.*;
 public class DBConfig {
 public Connection con;
 public Statement stmt;
 public PreparedStatement pstmt;
 public ResultSet rst;
 public DBConfig()
 {
     try
     {
         
         Class.forName("com.mysql.jdbc.Driver");
         con=DriverManager.getConnection("jdbc:mysql://localhost:3306/rapid_mart","root","0000");
                 
     }
     catch(Exception e)
     {
         e.printStackTrace();
     }
 }
}
