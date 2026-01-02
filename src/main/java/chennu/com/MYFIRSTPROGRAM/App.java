package chennu.com.MYFIRSTPROGRAM;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws ClassNotFoundException 
    {
    	String url="jdbc:mysql://localhost:3306/fsada4";
        String un="root";
        String pwd="Shruthi_2006";
         Class.forName("com.mysql.cj.jdbc.Driver");
         try {
         Connection con=DriverManager.getConnection(url,un,pwd);
         Statement s=con.createStatement();
         ResultSet rs=s.executeQuery("select * from student1");
         while(rs.next()) {
        	 System.out.println(rs.getInt("idStudent1") + "|" +rs.getString("Name")+ "|" +rs.getNString("Address"));
         }
         System.out.println("completed Successfully");
         }
         catch(SQLException e) {
        	 e.printStackTrace();
         }
    }
}

