/*
 * Import the package --->java.sql
 * Load and Register the driver------>com.mysql.jdbc.Driver
 * Establish the connection---->Create object of connection interface
 * Create a statement---->Create object of statement interface
 * Execute the querry
 * Process the result
 * Close
 */
import java.sql.*;

public class Fetch_data {
    public static void main(String[] args) throws Exception {
            String url = "jdbc:mysql://localhost:3306/aliens";
            String uname  = "root";
            String pword = "";

            String query = "select * from student";

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, uname, pword);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
           
            String userData = "";
            while( rs.next()) {
                userData = rs.getInt(1) + ":" + rs.getString(2);
                System.out.println(userData);
            }
            
            st.close();
            con.close();
            
    }
}